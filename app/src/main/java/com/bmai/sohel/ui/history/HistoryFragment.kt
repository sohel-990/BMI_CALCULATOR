package com.bmai.sohel.ui.history

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.bmai.sohel.R
import com.bmai.sohel.data.BmiRecord
import com.bmai.sohel.databinding.FragmentHistoryBinding
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class HistoryFragment : Fragment() {

    private var _binding: FragmentHistoryBinding? = null
    private val binding get() = _binding!!
    private val viewModel: HistoryViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHistoryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = HistoryAdapter { record ->
            viewModel.deleteRecord(record)
        }

        binding.historyRecyclerView.layoutManager = LinearLayoutManager(context)
        binding.historyRecyclerView.adapter = adapter

        viewModel.allRecords.observe(viewLifecycleOwner) { records ->
            adapter.submitList(records)
            binding.emptyHistoryTextView.visibility = if (records.isEmpty()) View.VISIBLE else View.GONE
            updateChart(records)
        }

        binding.deleteAllButton.setOnClickListener {
            showDeleteAllDialog()
        }
    }

    private fun updateChart(records: List<BmiRecord>) {
        if (records.isEmpty()) {
            binding.bmiChart.visibility = View.GONE
            return
        }
        binding.bmiChart.visibility = View.VISIBLE

        val entries = records.reversed().mapIndexed { index, record ->
            Entry(index.toFloat(), record.bmi)
        }

        val dataSet = LineDataSet(entries, "BMI Progress").apply {
            color = ContextCompat.getColor(requireContext(), R.color.primary)
            setCircleColor(color)
            lineWidth = 2f
            setDrawValues(false)
            setDrawFilled(true)
            fillAlpha = 50
        }

        binding.bmiChart.apply {
            data = LineData(dataSet)
            description.isEnabled = false
            xAxis.position = XAxis.XAxisPosition.BOTTOM
            xAxis.setDrawGridLines(false)
            axisRight.isEnabled = false
            animateX(1000)
            invalidate()
        }
    }

    private fun showDeleteAllDialog() {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Delete All History")
            .setMessage("Are you sure you want to delete all BMI records?")
            .setPositiveButton("Delete") { _, _ ->
                viewModel.deleteAll()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
