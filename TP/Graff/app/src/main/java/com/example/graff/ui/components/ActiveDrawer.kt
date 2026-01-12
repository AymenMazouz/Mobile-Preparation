package com.example.graff.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import com.example.graff.data.ColoredPath
import com.example.graff.data.Sketch

@Composable
fun ActiveDrawer(
    color: Color,
    modifier: Modifier = Modifier
) {
    var sketch by remember { mutableStateOf(Sketch.createEmpty()) }

    // Utiliser rememberUpdatedState pour capturer la couleur actuelle
    val currentColor by rememberUpdatedState(newValue = color)

    Box(modifier = modifier) {
        SketchCanvas(
            sketch = sketch,
            onSketchChange = { sketch = it },
            modifier = Modifier.fillMaxSize()
        )
        PointerCapturer(
            modifier = Modifier.fillMaxSize(),
            onNewPointerPosition = { offset, isNew ->
                if (isNew) {
                    // Nouveau tracé avec la couleur actuelle
                    sketch = sketch + currentColor
                    // Ajouter le premier point
                    sketch = sketch + offset
                } else {
                    // Continuer le tracé existant
                    sketch = sketch + offset
                }
            }
        )
    }
}
