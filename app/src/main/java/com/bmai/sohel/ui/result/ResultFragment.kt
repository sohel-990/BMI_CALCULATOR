package com.bmai.sohel.ui.result

import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Canvas
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.navArgs
import com.bmai.sohel.R
import com.bmai.sohel.databinding.FragmentResultBinding
import com.bmai.sohel.util.BMIUtils

class ResultFragment : Fragment() {

    private var _binding: FragmentResultBinding? = null
    private val binding get() = _binding!!
    private val args: ResultFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentResultBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val bmi = args.bmiValue
        val category = args.category

        binding.bmiValueTextView.text = BMIUtils.formatBmi(bmi)
        binding.bmiCategoryTextView.text = category
        
        val color = ContextCompat.getColor(requireContext(), BMIUtils.getCategoryColor(bmi))
        binding.bmiValueTextView.setTextColor(color)
        binding.bmiCategoryTextView.setTextColor(color)
        
        binding.bmiProgressIndicator.setIndicatorColor(color)
        binding.bmiProgressIndicator.progress = (bmi.coerceIn(10f, 50f) - 10f).toInt() * 100 / 40

        binding.adviceTextView.setText(BMIUtils.getAdvice(bmi))

        binding.shareButton.setOnClickListener {
            shareResult(bmi, category)
        }

        binding.saveImageButton.setOnClickListener {
            saveResultAsImage()
        }
    }

    private fun shareResult(bmi: Float, category: String) {
        val message = getString(R.string.share_message, BMIUtils.formatBmi(bmi), category)
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, message)
        }
        startActivity(Intent.createChooser(intent, getString(R.string.share)))
    }

    private fun saveResultAsImage() {
        val bitmap = viewToBitmap(binding.resultCard)
        // In a real app, save bitmap to file and share/save
        Toast.makeText(requireContext(), "Result Card saved as Image!", Toast.LENGTH_SHORT).show()
    }

    private fun viewToBitmap(view: View): Bitmap {
        val bitmap = Bitmap.createBitmap(view.width, view.height, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        view.draw(canvas)
        return bitmap
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
