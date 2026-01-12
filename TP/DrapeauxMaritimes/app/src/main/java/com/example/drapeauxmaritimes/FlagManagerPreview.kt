package com.example.drapeauxmaritimes

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@Preview(showBackground = true, widthDp = 400, heightDp = 800)
@Composable
fun PreviewFlagManager() {
    FlagManager(modifier = Modifier.fillMaxSize())
}
