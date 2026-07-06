package com.bmai.sohel

import com.bmai.sohel.util.BMIUtils
import org.junit.Assert.assertEquals
import org.junit.Test

class BMIUtilsTest {

    @Test
    fun testBmiCalculation() {
        val height = 175f // cm
        val weight = 70f // kg
        val expectedBmi = 22.86f // 70 / (1.75 * 1.75)
        
        val actualBmi = BMIUtils.calculateBMI(weight, height)
        assertEquals(expectedBmi, actualBmi, 0.01f)
    }

    @Test
    fun testBmiCategory() {
        assertEquals("Normal Weight", BMIUtils.getCategory(22.8f))
        assertEquals("Underweight", BMIUtils.getCategory(17.0f))
        assertEquals("Overweight", BMIUtils.getCategory(27.0f))
        assertEquals("Obesity Class I", BMIUtils.getCategory(32.0f))
    }
}
