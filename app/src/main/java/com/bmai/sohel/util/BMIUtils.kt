package com.bmai.sohel.util

import com.bmai.sohel.R
import java.util.Locale

object BMIUtils {

    fun calculateBMI(weight: Float, heightCm: Float): Float {
        val heightM = heightCm / 100
        return weight / (heightM * heightM)
    }

    fun lbsToKg(lbs: Float): Float = lbs * 0.453592f
    
    fun ftInToCm(ft: Int, inches: Int): Float = (ft * 30.48f) + (inches * 2.54f)

    fun getCategory(bmi: Float): String {
        return when {
            bmi < 18.5 -> "Underweight"
            bmi < 25 -> "Normal Weight"
            bmi < 30 -> "Overweight"
            bmi < 35 -> "Obesity Class I"
            bmi < 40 -> "Obesity Class II"
            else -> "Obesity Class III"
        }
    }

    fun getCategoryColor(bmi: Float): Int {
        return when {
            bmi < 18.5 -> R.color.bmi_underweight
            bmi < 25 -> R.color.bmi_normal
            bmi < 30 -> R.color.bmi_overweight
            bmi < 35 -> R.color.bmi_obese_i
            bmi < 40 -> R.color.bmi_obese_ii
            else -> R.color.bmi_obese_iii
        }
    }

    fun getAdvice(bmi: Float): Int {
        return when {
            bmi < 18.5 -> R.string.advice_underweight
            bmi < 25 -> R.string.advice_normal
            bmi < 30 -> R.string.advice_overweight
            else -> R.string.advice_obese
        }
    }

    fun formatBmi(bmi: Float): String {
        return String.format(Locale.US, "%.2f", bmi)
    }

    fun getIdealWeightRange(heightCm: Float): String {
        val heightM = heightCm / 100
        val minWeight = 18.5f * (heightM * heightM)
        val maxWeight = 24.9f * (heightM * heightM)
        return String.format(Locale.US, "%.1f kg - %.1f kg", minWeight, maxWeight)
    }
}
