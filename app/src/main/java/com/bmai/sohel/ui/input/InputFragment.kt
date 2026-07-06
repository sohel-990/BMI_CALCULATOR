package com.bmai.sohel.ui.input

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.bmai.sohel.R
import com.bmai.sohel.databinding.FragmentInputBinding
import com.bmai.sohel.util.BMIUtils

class InputFragment : Fragment() {

    private var _binding: FragmentInputBinding? = null
    private val binding get() = _binding!!
    private val viewModel: InputViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentInputBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.calculateButton.setOnClickListener {
            calculateBmi()
        }

        binding.clearButton.setOnClickListener {
            clearInputs()
        }

        binding.historyButton.setOnClickListener {
            findNavController().navigate(R.id.historyFragment)
        }
    }

    private fun calculateBmi() {
        val heightStr = binding.heightEditText.text.toString()
        val weightStr = binding.weightEditText.text.toString()
        val ageStr = binding.ageEditText.text.toString()

        if (heightStr.isEmpty() || weightStr.isEmpty() || ageStr.isEmpty()) {
            Toast.makeText(context, R.string.err_empty_field, Toast.LENGTH_SHORT).show()
            return
        }

        val height = heightStr.toFloat()
        val weight = weightStr.toFloat()

        if (height <= 0 || weight <= 0) {
            Toast.makeText(context, R.string.err_invalid_value, Toast.LENGTH_SHORT).show()
            return
        }

        val bmi = BMIUtils.calculateBMI(weight, height)
        val category = BMIUtils.getCategory(bmi)

        viewModel.saveRecord(height, weight, bmi, category, true)

        val action = InputFragmentDirections.actionInputFragmentToResultFragment(bmi, category)
        findNavController().navigate(action)
    }

    private fun clearInputs() {
        binding.heightEditText.text?.clear()
        binding.weightEditText.text?.clear()
        binding.ageEditText.text?.clear()
        binding.genderRadioGroup.check(R.id.maleRadioButton)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
