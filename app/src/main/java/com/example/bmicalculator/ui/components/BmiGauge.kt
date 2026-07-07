package com.example.bmicalculator.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun BmiGauge(
    bmi: Float,
    modifier: Modifier = Modifier.size(200.dp)
) {
    val animatedBmi by animateFloatAsState(
        targetValue = bmi,
        animationSpec = tween(durationMillis = 1000),
        label = "BmiAnimation"
    )

    val colors = listOf(
        Color(0xFF3F51B5), // Underweight
        Color(0xFF4CAF50), // Normal
        Color(0xFFFFEB3B), // Overweight
        Color(0xFFFF9800), // Obese I
        Color(0xFFF44336)  // Obese II/III
    )

    Canvas(modifier = modifier) {
        val sweepAngle = 180f
        val startAngle = 180f
        val strokeWidth = 20.dp.toPx()
        
        // Draw segments
        val segmentAngle = sweepAngle / colors.size
        colors.forEachIndexed { index, color ->
            drawArc(
                color = color,
                startAngle = startAngle + (index * segmentAngle),
                sweepAngle = segmentAngle,
                useCenter = false,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Butt)
            )
        }

        // Draw needle
        val normalizedBmi = (animatedBmi - 10).coerceIn(0f, 40f) / 40f
        val needleAngle = startAngle + (normalizedBmi * sweepAngle)
        val angleRad = Math.toRadians(needleAngle.toDouble())
        val centerPos = center
        val radius = size.minDimension / 2 - strokeWidth
        
        val endX = centerPos.x + radius * cos(angleRad).toFloat()
        val endY = centerPos.y + radius * sin(angleRad).toFloat()
        
        drawLine(
            color = Color.Black,
            start = centerPos,
            end = androidx.compose.ui.geometry.Offset(endX, endY),
            strokeWidth = 5.dp.toPx(),
            cap = StrokeCap.Round
        )
    }
}
