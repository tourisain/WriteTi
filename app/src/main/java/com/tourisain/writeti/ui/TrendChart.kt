package com.tourisain.writeti.ui

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.unit.dp
import kotlin.math.max

@Composable
fun TrendChart(
    weights: List<Double>,
    modifier: Modifier = Modifier
) {
    val reveal = remember { Animatable(0f) }
    LaunchedEffect(weights) {
        reveal.snapTo(0f)
        reveal.animateTo(1f, animationSpec = tween(durationMillis = 950, easing = FastOutSlowInEasing))
    }

    Canvas(
        modifier
            .fillMaxWidth()
            .height(92.dp)
    ) {
        if (weights.size < 2) return@Canvas

        val padX = 5.dp.toPx()
        val padTop = 9.dp.toPx()
        val padBottom = 5.dp.toPx()
        val chartHeight = (size.height - padTop - padBottom).coerceAtLeast(1f)
        val chartWidth = (size.width - padX * 2f).coerceAtLeast(1f)

        val minWeight = weights.min()
        val maxWeight = weights.max()
        val span = max(maxWeight - minWeight, 0.4)
        val middle = (maxWeight + minWeight) / 2.0
        val lower = middle - span * 0.62
        val upper = middle + span * 0.62

        val points = weights.mapIndexed { index, value ->
            val x = padX + chartWidth * index / (weights.size - 1).toFloat()
            val norm = ((value - lower) / (upper - lower)).coerceIn(0.0, 1.0)
            val y = padTop + chartHeight * (1f - norm.toFloat())
            Offset(x, y)
        }

        fun buildLine(): Path {
            val path = Path()
            path.moveTo(points.first().x, points.first().y)
            for (i in 0 until points.size - 1) {
                val p0 = points[max(i - 1, 0)]
                val p1 = points[i]
                val p2 = points[i + 1]
                val p3 = points[minOf(i + 2, points.size - 1)]
                val cp1x = p1.x + (p2.x - p0.x) / 6f
                val cp1y = p1.y + (p2.y - p0.y) / 6f
                val cp2x = p2.x - (p3.x - p1.x) / 6f
                val cp2y = p2.y - (p3.y - p1.y) / 6f
                path.cubicTo(cp1x, cp1y, cp2x, cp2y, p2.x, p2.y)
            }
            return path
        }

        val linePath = buildLine()
        val areaPath = Path().apply {
            addPath(linePath)
            lineTo(points.last().x, size.height - padBottom)
            lineTo(points.first().x, size.height - padBottom)
            close()
        }

        drawLine(
            color = Ink.copy(alpha = 0.055f),
            start = Offset(0f, size.height - padBottom),
            end = Offset(size.width, size.height - padBottom),
            strokeWidth = 0.6.dp.toPx()
        )

        clipRect(right = size.width * reveal.value) {
            drawPath(
                path = areaPath,
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Ink.copy(alpha = 0.055f),
                        Ink.copy(alpha = 0.012f),
                        Ink.copy(alpha = 0f)
                    ),
                    startY = padTop,
                    endY = size.height
                )
            )
            drawPath(
                path = linePath,
                color = Ink.copy(alpha = 0.86f),
                style = Stroke(
                    width = 1.25.dp.toPx(),
                    cap = StrokeCap.Round,
                    join = StrokeJoin.Round
                )
            )
        }

        val dotAlpha = ((reveal.value - 0.72f) / 0.28f).coerceIn(0f, 1f)
        if (dotAlpha > 0f) {
            val last = points.last()
            drawCircle(
                color = Ink.copy(alpha = 0.10f * dotAlpha),
                radius = 7.5.dp.toPx(),
                center = last
            )
            drawCircle(
                color = Ink.copy(alpha = 0.92f * dotAlpha),
                radius = 3.0.dp.toPx(),
                center = last
            )
        }
    }
}
