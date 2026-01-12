package com.example.graff.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import com.example.graff.data.ColoredPath
import com.example.graff.data.Sketch

@Composable
fun SketchCanvas(
    sketch: Sketch,
    onSketchChange: (Sketch) -> Unit,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier
        .pointerInput(Unit) {
            detectDragGestures { change, _ ->
                onSketchChange(sketch + change.position)
            }
        }
    ) {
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
