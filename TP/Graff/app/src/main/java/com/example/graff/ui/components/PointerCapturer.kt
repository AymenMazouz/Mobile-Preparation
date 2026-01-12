package com.example.graff.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.changedToDown
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.unit.IntSize

@Composable
fun PointerCapturer(
    modifier: Modifier = Modifier,
    onNewPointerPosition: (Offset, Boolean) -> Unit
) {
    var boxSize = IntSize.Zero

    Box(
        modifier = modifier
            .onSizeChanged { boxSize = it }
            .pointerInput(Unit) {
                awaitPointerEventScope {
                    while (true) {
                        val event = awaitPointerEvent()
                        event.changes.forEach { pointer ->
                            val position = pointer.position
                            val isNew = pointer.changedToDown()

                            // Borner la position aux limites du composant
                            val boundedX = position.x.coerceIn(0f, boxSize.width.toFloat())
                            val boundedY = position.y.coerceIn(0f, boxSize.height.toFloat())
                            val boundedPosition = Offset(boundedX, boundedY)

                            onNewPointerPosition(boundedPosition, isNew)
                        }
                    }
                }
            }
    )
}
