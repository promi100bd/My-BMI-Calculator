package com.example.bmicalculator.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bmicalculator.database.BmiDao
import com.example.bmicalculator.model.BmiRecord
import com.example.bmicalculator.utils.BmiUtils
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class BmiViewModel(private val bmiDao: BmiDao) : ViewModel() {

    private val _weight = MutableStateFlow(69.0f)
    val weight: StateFlow<Float> = _weight.asStateFlow()

    private val _height = MutableStateFlow(167.0f) // cm
    val height: StateFlow<Float> = _height.asStateFlow()

    private val _age = MutableStateFlow(21)
    val age: StateFlow<Int> = _age.asStateFlow()

    private val _gender = MutableStateFlow("Male")
    val gender: StateFlow<String> = _gender.asStateFlow()

    fun setWeight(value: Float) { _weight.value = value }
    fun setHeight(value: Float) { _height.value = value }
    fun setAge(value: Int) { _age.value = value }
    fun setGender(value: String) { _gender.value = value }

    fun calculateBmi(): Float {
        return BmiUtils.calculateBmi(_weight.value, _height.value)
    }

    fun saveRecord() {
        viewModelScope.launch {
            val bmi = calculateBmi()
            val record = BmiRecord(
                weight = _weight.value,
                height = _height.value,
                bmi = bmi,
                category = BmiUtils.getBmiCategory(bmi),
                gender = _gender.value,
                age = _age.value
            )
            bmiDao.insertRecord(record)
        }
    }
}
