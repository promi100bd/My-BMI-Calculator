package com.example.bmicalculator.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bmicalculator.ui.components.BmiGauge
import com.example.bmicalculator.ui.theme.PrimaryBlue
import com.example.bmicalculator.ui.theme.SuccessGreen
import com.example.bmicalculator.utils.BmiUtils

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResultScreen(
    bmi: Float,
    weight: Float,
    height: Float,
    gender: String,
    age: Int,
    onSave: () -> Unit,
    onDiscard: () -> Unit
) {
    val category = BmiUtils.getBmiCategory(bmi)
    val color = BmiUtils.getCategoryColor(bmi)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {},
                navigationIcon = {
                    TextButton(onClick = onDiscard) {
                        Text("Discard", color = Color.Gray)
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            BmiGauge(bmi = bmi, modifier = Modifier.size(240.dp))
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text("Your BMI is ...", fontSize = 18.sp, fontWeight = FontWeight.Medium)
            Text(String.format("%.1f", bmi), fontSize = 64.sp, fontWeight = FontWeight.Bold)
            
            Surface(
                color = color,
                shape = RoundedCornerShape(24.dp),
                modifier = Modifier.padding(vertical = 8.dp)
            ) {
                Text(
                    text = category,
                    color = Color.White,
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp),
                    fontWeight = FontWeight.Bold
                )
            }
            
            Text(
                text = "${String.format("%.2f", weight)} kg | ${String.format("%.0f", height)} cm | $gender | $age years old",
                color = Color.Gray,
                fontSize = 14.sp
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // BMI Category list
            BmiCategoryList(selectedCategory = category)
            
            Spacer(modifier = Modifier.weight(1f))
            
            Button(
                onClick = onSave,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                shape = RoundedCornerShape(28.dp)
            ) {
                Text("Save", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            }
        }
    }
}

@Composable
fun BmiCategoryList(selectedCategory: String) {
    val categories = listOf(
        "Very severely underweight" to "<16",
        "Severely underweight" to "16.0-16.9",
        "Underweight" to "17.0-18.4",
        "Normal" to "18.5-24.9",
        "Overweight" to "25.0-29.9",
        "Obese Class I" to "30.0-34.9",
        "Obese Class II" to "35.0-39.9",
        "Obese Class III" to "≥40.0"
    )
    
    Column(modifier = Modifier.fillMaxWidth()) {
        categories.forEach { (name, range) ->
            val isSelected = name == selectedCategory
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
                    .background(
                        if (isSelected) SuccessGreen.copy(alpha = 0.1f) else Color.Transparent,
                        RoundedCornerShape(8.dp)
                    )
                    .padding(8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .background(
                                color = when(name) {
                                    "Underweight", "Severely underweight", "Very severely underweight" -> Color(0xFF3F51B5)
                                    "Normal" -> Color(0xFF4CAF50)
                                    "Overweight" -> Color(0xFFFFEB3B)
                                    "Obese Class I" -> Color(0xFFFF9800)
                                    else -> Color(0xFFF44336)
                                },
                                shape = RoundedCornerShape(5.dp)
                            )
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(name, fontSize = 14.sp, fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal)
                }
                Text(range, fontSize = 14.sp, color = Color.Gray)
            }
        }
    }
}
