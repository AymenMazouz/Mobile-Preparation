package com.example.graff.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import com.example.graff.data.Sketch

@Composable
fun SketchViewer(sketch: Sketch, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        sketch.paths.forEach { path ->
            if (path.size > 1) {
                val drawPath = Path().apply {
                    moveTo(path[0].x, path[0].y)
                    for (i in 1 until path.size) {
                        lineTo(path[i].x, path[i].y)
                    }
                }
                drawPath(drawPath, path.color, style = Stroke(width = 4f))
            }
        }
    }
}
