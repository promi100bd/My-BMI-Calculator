package com.example.bmicalculator.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bmicalculator.ui.theme.PrimaryBlue
import com.example.bmicalculator.viewmodel.BmiViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalculatorScreen(
    viewModel: BmiViewModel,
    onCalculate: () -> Unit,
    onNavigateToMe: () -> Unit
) {
    val weight by viewModel.weight.collectAsState()
    val height by viewModel.height.collectAsState()
    val age by viewModel.age.collectAsState()
    val gender by viewModel.gender.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Calculator", fontWeight = FontWeight.Bold) },
                actions = {
                    IconButton(onClick = onNavigateToMe) {
                        Icon(Icons.Default.Person, contentDescription = "Me")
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
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                InputCard(
                    label = "Weight",
                    value = String.format("%.2f", weight),
                    unitOptions = listOf("lb", "kg"),
                    selectedUnit = "kg",
                    onValueChange = { viewModel.setWeight(it.toFloatOrNull() ?: weight) }
                )
                InputCard(
                    label = "Height",
                    value = String.format("%.0f", height),
                    unitOptions = listOf("ft-in", "cm"),
                    selectedUnit = "cm",
                    onValueChange = { viewModel.setHeight(it.toFloatOrNull() ?: height) }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text("Time", fontSize = 14.sp, color = Color.Gray)
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                SelectableCard(label = "Today", isSelected = true)
                SelectableCard(label = "Evening", isSelected = false)
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text("Age", fontSize = 14.sp, color = Color.Gray)
            AgePicker(age = age, onAgeChange = { viewModel.setAge(it) })

            Spacer(modifier = Modifier.height(16.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                GenderCard(label = "Male", isSelected = gender == "Male", onClick = { viewModel.setGender("Male") })
                GenderCard(label = "Female", isSelected = gender == "Female", onClick = { viewModel.setGender("Female") })
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = onCalculate,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                shape = RoundedCornerShape(28.dp)
            ) {
                Text("CALCULATE", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            }
        }
    }
}

@Composable
fun InputCard(
    label: String,
    value: String,
    unitOptions: List<String>,
    selectedUnit: String,
    onValueChange: (String) -> Unit
) {
    var showDialog by remember { mutableStateOf(false) }
    var tempValue by remember { mutableStateOf(value) }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Enter $label") },
            text = {
                OutlinedTextField(
                    value = tempValue,
                    onValueChange = { tempValue = it },
                    keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                        keyboardType = androidx.compose.ui.text.input.KeyboardType.Decimal
                    )
                )
            },
            confirmButton = {
                Button(onClick = {
                    onValueChange(tempValue)
                    showDialog = false
                }) {
                    Text("OK")
                }
            }
        )
    }

    Card(
        modifier = Modifier.width(160.dp).clickable { showDialog = true },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(label, fontSize = 12.sp, color = Color.Gray)
            Text(value, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Row(
                modifier = Modifier
                    .background(Color(0xFFF0F0F0), RoundedCornerShape(12.dp))
                    .padding(2.dp)
            ) {
                unitOptions.forEach { unit ->
                    val isSelected = unit == selectedUnit
                    Box(
                        modifier = Modifier
                            .background(
                                if (isSelected) Color.White else Color.Transparent,
                                RoundedCornerShape(10.dp)
                            )
                            .padding(horizontal = 12.dp, vertical = 4.dp)
                    ) {
                        Text(unit, fontSize = 12.sp, fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal)
                    }
                }
            }
        }
    }
}

@Composable
fun SelectableCard(label: String, isSelected: Boolean) {
    Card(
        modifier = Modifier.width(160.dp).height(80.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = if (isSelected) Color.White else Color(0xFFF0F0F0))
    ) {
        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
            Text(label, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun AgePicker(age: Int, onAgeChange: (Int) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        (age - 2..age + 2).forEach { a ->
            Text(
                text = a.toString(),
                fontSize = if (a == age) 28.sp else 20.sp,
                fontWeight = if (a == age) FontWeight.Bold else FontWeight.Normal,
                color = if (a == age) Color.Black else Color.LightGray,
                modifier = Modifier.padding(horizontal = 8.dp).clickable { onAgeChange(a) }
            )
        }
    }
}

@Composable
fun GenderCard(label: String, isSelected: Boolean, onClick: () -> Unit) {
    Card(
        modifier = Modifier.width(160.dp).height(100.dp).clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = if (isSelected) Color.White else Color(0xFFF0F0F0)),
        border = if (isSelected) BorderStroke(2.dp, PrimaryBlue) else null
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(if (label == "Male") "♂" else "♀", fontSize = 32.sp)
            Text(label, fontSize = 14.sp)
        }
    }
}
