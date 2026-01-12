package com.example.drapeauxmaritimes

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun FlagManager(modifier: Modifier = Modifier) {
    var selectedFlag by remember { mutableStateOf<Char?>(null) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(top = 50.dp, bottom = 34.dp, start = 15.dp)
    ) {

        FlagGrid(
            selectedFlag = selectedFlag,
            onClick = { letter ->
                selectedFlag = if (selectedFlag == letter) null else letter
            },
            modifier = Modifier.weight(1f)
        )

        selectedFlag?.let { letter ->
            ICSFlag.findFlag(letter)?.let { flag ->
                FlagInfoBox(flag, modifier = Modifier.fillMaxWidth())
            }
        }
    }
}
