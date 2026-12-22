package com.nexora.app.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

enum class NexoraIconKind {
    Home,
    Explore,
    Reels,
    Messages,
    Profile,
    Create,
    Search,
    Heart,
    Bookmark,
    Send,
    Back,
    Photo,
    More,
    Close,
}

@Composable
fun NexoraIcon(
    kind: NexoraIconKind,
    tint: Color,
    modifier: Modifier = Modifier,
    size: Dp = 24.dp,
    description: String? = null,
) {
    val semanticModifier = if (description == null) {
        modifier
    } else {
        modifier.semantics { contentDescription = description }
    }

    Canvas(semanticModifier.size(size)) {
        drawNexoraIcon(kind, tint)
    }
}

private fun DrawScope.drawNexoraIcon(kind: NexoraIconKind, color: Color) {
    val unit = size.minDimension / 24f
    val left = (size.width - size.minDimension) / 2f
    val top = (size.height - size.minDimension) / 2f
    val strokeWidth = unit * 1.8f
    val stroke = Stroke(
        width = strokeWidth,
        cap = StrokeCap.Round,
        join = StrokeJoin.Round,
    )
    fun point(x: Float, y: Float) = Offset(left + x * unit, top + y * unit)
    fun line(x1: Float, y1: Float, x2: Float, y2: Float) {
        drawLine(color, point(x1, y1), point(x2, y2), strokeWidth, cap = StrokeCap.Round)
    }

    when (kind) {
        NexoraIconKind.Home -> {
            val path = Path().apply {
                moveTo(point(3.5f, 10.5f).x, point(3.5f, 10.5f).y)
                lineTo(point(12f, 3.5f).x, point(12f, 3.5f).y)
                lineTo(point(20.5f, 10.5f).x, point(20.5f, 10.5f).y)
                lineTo(point(18.5f, 10.5f).x, point(18.5f, 10.5f).y)
                lineTo(point(18.5f, 20f).x, point(18.5f, 20f).y)
                lineTo(point(5.5f, 20f).x, point(5.5f, 20f).y)
                lineTo(point(5.5f, 10.5f).x, point(5.5f, 10.5f).y)
                close()
            }
            drawPath(path, color, style = stroke)
            line(10f, 20f, 10f, 14f)
            line(10f, 14f, 14f, 14f)
            line(14f, 14f, 14f, 20f)
        }

        NexoraIconKind.Explore, NexoraIconKind.Search -> {
            drawCircle(color, strokeWidth, point(10.5f, 10.5f), style = stroke)
            line(15.5f, 15.5f, 21f, 21f)
        }

        NexoraIconKind.Reels -> {
            drawRoundRect(
                color,
                topLeft = point(4f, 3f),
                size = Size(16f * unit, 18f * unit),
                cornerRadius = CornerRadius(2f * unit),
                style = stroke,
            )
            line(4.5f, 8f, 19.5f, 8f)
            line(8f, 3.5f, 11f, 8f)
            line(15f, 3.5f, 18f, 8f)
            val play = Path().apply {
                moveTo(point(10f, 11f).x, point(10f, 11f).y)
                lineTo(point(15f, 14f).x, point(15f, 14f).y)
                lineTo(point(10f, 17f).x, point(10f, 17f).y)
                close()
            }
            drawPath(play, color)
        }

        NexoraIconKind.Messages -> {
            val bubble = Path().apply {
                moveTo(point(5f, 4f).x, point(5f, 4f).y)
                lineTo(point(19f, 4f).x, point(19f, 4f).y)
                quadraticTo(point(21f, 4f).x, point(21f, 4f).y, point(21f, 6f).x, point(21f, 6f).y)
                lineTo(point(21f, 16f).x, point(21f, 16f).y)
                quadraticTo(point(21f, 18f).x, point(21f, 18f).y, point(19f, 18f).x, point(19f, 18f).y)
                lineTo(point(10f, 18f).x, point(10f, 18f).y)
                lineTo(point(5f, 21f).x, point(5f, 21f).y)
                lineTo(point(6f, 18f).x, point(6f, 18f).y)
                quadraticTo(point(3f, 18f).x, point(3f, 18f).y, point(3f, 15f).x, point(3f, 15f).y)
                lineTo(point(3f, 6f).x, point(3f, 6f).y)
                quadraticTo(point(3f, 4f).x, point(3f, 4f).y, point(5f, 4f).x, point(5f, 4f).y)
                close()
            }
            drawPath(bubble, color, style = stroke)
            line(7f, 9f, 17f, 9f)
            line(7f, 13f, 14f, 13f)
        }

        NexoraIconKind.Profile -> {
            drawCircle(color, strokeWidth, point(12f, 7.5f), style = stroke)
            val shoulders = Path().apply {
                moveTo(point(4f, 20f).x, point(4f, 20f).y)
                cubicTo(
                    point(4f, 16f).x, point(4f, 16f).y,
                    point(7f, 14f).x, point(7f, 14f).y,
                    point(12f, 14f).x, point(12f, 14f).y,
                )
                cubicTo(
                    point(17f, 14f).x, point(17f, 14f).y,
                    point(20f, 16f).x, point(20f, 16f).y,
                    point(20f, 20f).x, point(20f, 20f).y,
                )
            }
            drawPath(shoulders, color, style = stroke)
        }

        NexoraIconKind.Create -> {
            line(12f, 4f, 12f, 20f)
            line(4f, 12f, 20f, 12f)
        }

        NexoraIconKind.Heart -> {
            val heart = Path().apply {
                moveTo(point(12f, 20f).x, point(12f, 20f).y)
                cubicTo(
                    point(10f, 18f).x, point(10f, 18f).y,
                    point(3f, 13f).x, point(3f, 13f).y,
                    point(3f, 8f).x, point(3f, 8f).y,
                )
                cubicTo(
                    point(3f, 3f).x, point(3f, 3f).y,
                    point(9f, 2f).x, point(9f, 2f).y,
                    point(12f, 7f).x, point(12f, 7f).y,
                )
                cubicTo(
                    point(15f, 2f).x, point(15f, 2f).y,
                    point(21f, 3f).x, point(21f, 3f).y,
                    point(21f, 8f).x, point(21f, 8f).y,
                )
                cubicTo(
                    point(21f, 13f).x, point(21f, 13f).y,
                    point(14f, 18f).x, point(14f, 18f).y,
                    point(12f, 20f).x, point(12f, 20f).y,
                )
            }
            drawPath(heart, color, style = stroke)
        }

        NexoraIconKind.Bookmark -> {
            val bookmark = Path().apply {
                moveTo(point(6f, 4f).x, point(6f, 4f).y)
                lineTo(point(18f, 4f).x, point(18f, 4f).y)
                lineTo(point(18f, 21f).x, point(18f, 21f).y)
                lineTo(point(12f, 17f).x, point(12f, 17f).y)
                lineTo(point(6f, 21f).x, point(6f, 21f).y)
                close()
            }
            drawPath(bookmark, color, style = stroke)
        }

        NexoraIconKind.Send -> {
            val send = Path().apply {
                moveTo(point(3f, 4f).x, point(3f, 4f).y)
                lineTo(point(21f, 12f).x, point(21f, 12f).y)
                lineTo(point(3f, 20f).x, point(3f, 20f).y)
                lineTo(point(7f, 12f).x, point(7f, 12f).y)
                close()
            }
            drawPath(send, color, style = stroke)
            line(7f, 12f, 21f, 12f)
        }

        NexoraIconKind.Back -> {
            line(19f, 12f, 5f, 12f)
            line(5f, 12f, 11f, 6f)
            line(5f, 12f, 11f, 18f)
        }

        NexoraIconKind.Photo -> {
            drawRoundRect(
                color,
                topLeft = point(3f, 4f),
                size = Size(18f * unit, 16f * unit),
                cornerRadius = CornerRadius(2f * unit),
                style = stroke,
            )
            drawCircle(color, strokeWidth, point(8f, 9f), style = stroke)
            val mountain = Path().apply {
                moveTo(point(5f, 17f).x, point(5f, 17f).y)
                lineTo(point(10f, 12f).x, point(10f, 12f).y)
                lineTo(point(13f, 15f).x, point(13f, 15f).y)
                lineTo(point(16f, 12f).x, point(16f, 12f).y)
                lineTo(point(19f, 17f).x, point(19f, 17f).y)
            }
            drawPath(mountain, color, style = stroke)
        }

        NexoraIconKind.More -> {
            listOf(6f, 12f, 18f).forEach { x ->
                drawCircle(color, unit * 1.2f, point(x, 12f))
            }
        }

        NexoraIconKind.Close -> {
            line(6f, 6f, 18f, 18f)
            line(18f, 6f, 6f, 18f)
        }
    }
}
