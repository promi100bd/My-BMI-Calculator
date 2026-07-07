package com.example.bmicalculator.utils

import com.example.bmicalculator.ui.theme.*
import androidx.compose.ui.graphics.Color

object BmiUtils {
    fun calculateBmi(weightKg: Float, heightCm: Float): Float {
        if (heightCm <= 0) return 0f
        val heightM = heightCm / 100f
        return weightKg / (heightM * heightM)
    }

    fun getBmiCategory(bmi: Float): String {
        return when {
            bmi < 16 -> "Very severely underweight"
            bmi < 17 -> "Severely underweight"
            bmi < 18.5 -> "Underweight"
            bmi < 25 -> "Normal"
            bmi < 30 -> "Overweight"
            bmi < 35 -> "Obese Class I"
            bmi < 40 -> "Obese Class II"
            else -> "Obese Class III"
        }
    }

    fun getCategoryColor(bmi: Float): Color {
        return when {
            bmi < 18.5 -> UnderweightBlue
            bmi < 25 -> NormalGreen
            bmi < 30 -> OverweightYellow
            bmi < 35 -> ObeseOrange
            else -> ExtremelyObeseRed
        }
    }
    
    fun kgToLb(kg: Float): Float = kg * 2.20462f
    fun lbToKg(lb: Float): Float = lb / 2.20462f
    fun cmToInches(cm: Float): Float = cm / 2.54f
    fun inchesToCm(inches: Float): Float = inches * 2.54f
}
