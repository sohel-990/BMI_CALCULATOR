package com.bmai.sohel.ui.history

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bmai.sohel.data.BmiRecord
import com.bmai.sohel.databinding.ItemHistoryBinding
import com.bmai.sohel.util.BMIUtils
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class HistoryAdapter(private val onDeleteClick: (BmiRecord) -> Unit) :
    ListAdapter<BmiRecord, HistoryAdapter.HistoryViewHolder>(DiffCallback) {

    class HistoryViewHolder(private val binding: ItemHistoryBinding) :
        RecyclerView.ViewHolder(binding.root) {
        
        fun bind(record: BmiRecord, onDeleteClick: (BmiRecord) -> Unit) {
            val dateFormat = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault())
            binding.dateTextView.text = dateFormat.format(Date(record.date))
            binding.bmiValueTextView.text = BMIUtils.formatBmi(record.bmi)
            binding.categoryTextView.text = record.category
            binding.detailsTextView.text = "${record.weight} kg | ${record.height} cm"
            
            binding.deleteButton.setOnClickListener {
                onDeleteClick(record)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HistoryViewHolder {
        val binding = ItemHistoryBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return HistoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: HistoryViewHolder, position: Int) {
        holder.bind(getItem(position), onDeleteClick)
    }

    companion object DiffCallback : DiffUtil.ItemCallback<BmiRecord>() {
        override fun areItemsTheSame(oldItem: BmiRecord, newItem: BmiRecord): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: BmiRecord, newItem: BmiRecord): Boolean {
            return oldItem == newItem
        }
    }
}
