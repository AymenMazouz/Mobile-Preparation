package com.example.drapeauxmaritimes

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Preview en grille avec carrés
@Preview(showBackground = true, widthDp = 400, heightDp = 900)
@Composable
fun PreviewAllFlagsGrid() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Drapeaux Maritimes",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )

        // Ligne 1 : Delta, Charlie, Echo
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FlagSquare("M", MikeFlag, Modifier.weight(1f))
            FlagSquare("A", AlfaFlag, Modifier.weight(1f))
            FlagSquare("Z", ZuluFlag, Modifier.weight(1f))

        }

        // Ligne 2 : Hotel, Juliet, Alfa
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FlagSquare("O", OscarFlag, Modifier.weight(1f))
            FlagSquare("U", UniformFlag, Modifier.weight(1f))
            FlagSquare("Z", ZuluFlag, Modifier.weight(1f))
        }

        // Ligne 3 : Bravo, Mike, Victor
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FlagSquare("A", AlfaFlag, Modifier.weight(1f))
            FlagSquare("I", IndiaFlag, Modifier.weight(1f))
            FlagSquare("V", VictorFlag, Modifier.weight(1f))
        }
        // Ligne 4 : Bravo, Mike, Victor
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FlagSquare("E", EchoFlag, Modifier.weight(1f))
            FlagSquare("H", HotelFlag, Modifier.weight(1f))
            FlagSquare("J", JulietFlag, Modifier.weight(1f))
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FlagSquare("C", CharlieFlag, Modifier.weight(1f))
            FlagSquare("B", BravoFlag, Modifier.weight(1f))
            FlagSquare("D", DeltaFlag, Modifier.weight(1f))
        }
    }
}

@Composable
fun FlagSquare(letter: String, flag: ICSFlag, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Carré du drapeau
        flag.Flag(
            modifier = Modifier
                .aspectRatio(1f) // Force un carré
                .border(2.dp, Color.Black)
        )
        Spacer(modifier = Modifier.height(4.dp))
        // Lettre en dessous
        Text(
            text = letter,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
    }
}



// Preview verticale - tous les drapeaux un sous l'autre
@Preview(showBackground = true, widthDp = 300, heightDp = 1200)
@Composable
fun PreviewAllFlagsVertical() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        FlagWithLabel("Delta (D)", DeltaFlag)
        FlagWithLabel("Charlie (C)", CharlieFlag)
        FlagWithLabel("Echo (E)", EchoFlag)
        FlagWithLabel("Hotel (H)", HotelFlag)
        FlagWithLabel("Juliet (J)", JulietFlag)
        FlagWithLabel("Alfa (A)", AlfaFlag)
        FlagWithLabel("Bravo (B)", BravoFlag)
        FlagWithLabel("Mike (M)", MikeFlag)
        FlagWithLabel("Victor (V)", VictorFlag)
    }
}

@Composable
fun FlagWithLabel(label: String, flag: ICSFlag) {
    Column {
        Text(
            text = label,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold
        )
        flag.Flag(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .border(1.dp, Color.Black)
        )
    }
}