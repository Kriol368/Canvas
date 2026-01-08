package com.example.canvas

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PointMode
import androidx.compose.ui.graphics.drawscope.Stroke

@Composable
fun MyCanvas() {
    Canvas(
        modifier = Modifier.fillMaxSize()
    ) {
        val canvasWidth = size.width
        val canvasHeight = size.height

        val gradient = Brush.verticalGradient(
            colors = listOf(Color(0xFF6A11CB), Color(0xFF2575FC)),
            startY = 0f,
            endY = canvasHeight
        )

        drawRect(
            brush = gradient,
            size = Size(canvasWidth, canvasHeight)
        )

        val centerX = canvasWidth / 2
        val centerY = canvasHeight / 2
        val circleRadius = 180f
        val squareSize = 80f
        val squareOffset = 280f

        drawCircle(
            color = Color.Red,
            center = Offset(centerX, centerY),
            radius = circleRadius,
            style = Stroke(width = 4f)
        )

        drawCircle(
            color = Color.White,
            center = Offset(centerX, centerY),
            radius = 12f
        )

        drawRect(
            color = Color.Red,
            topLeft = Offset(centerX - squareOffset, centerY - squareOffset),
            size = Size(squareSize, squareSize)
        )

        drawRect(
            color = Color.Blue,
            topLeft = Offset(centerX + squareOffset - squareSize, centerY - squareOffset),
            size = Size(squareSize, squareSize)
        )

        drawRect(
            color = Color.Yellow,
            topLeft = Offset(centerX - squareOffset, centerY + squareOffset - squareSize),
            size = Size(squareSize, squareSize)
        )

        drawRect(
            color = Color.Green,
            topLeft = Offset(centerX + squareOffset - squareSize, centerY + squareOffset - squareSize),
            size = Size(squareSize, squareSize)
        )

        val point = listOf(Offset(centerX, centerY))

        drawPoints(
            points = point,
            pointMode = PointMode.Points,
            color = Color.White,
            strokeWidth = 16f
        )
    }
}