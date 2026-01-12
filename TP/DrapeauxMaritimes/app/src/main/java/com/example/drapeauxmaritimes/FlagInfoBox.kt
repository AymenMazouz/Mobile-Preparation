package com.example.drapeauxmaritimes

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight

@Composable
fun FlagInfoBox(flag: ICSFlag, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Max)
            .padding(8.dp)
            .border(1.dp, Color.Gray),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(modifier = Modifier.weight(0.2f).fillMaxHeight()) {
            flag.Flag(Modifier.fillMaxSize())
        }

        Spacer(modifier = Modifier.width(8.dp))

        Column(modifier = Modifier.weight(0.8f).fillMaxHeight()) {
            Text(
                text = flag.codeWord.uppercase(),
                fontSize = 40.sp,
                fontWeight = FontWeight.Bold
            )
            Text(text = flag.message)
        }
    }
}
