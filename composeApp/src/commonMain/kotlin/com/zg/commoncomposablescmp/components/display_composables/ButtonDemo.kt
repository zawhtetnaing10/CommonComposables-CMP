package com.zg.commoncomposablescmp.components.display_composables

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun ButtonDemo(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        // Normal Button
        Button(
            onClick = {
                println("Button Tapped")
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.LightGray,
                contentColor = Color.Yellow,
                disabledContainerColor = Color.Gray,
                disabledContentColor = Color.DarkGray
            ),
            enabled = true,
            border = BorderStroke(width = 1.dp, color = Color.Blue),
            shape = RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp),
        ) {
            Text("Button")
        }

        // Elevated Button
        ElevatedButton(
            onClick = {
                println("Button Tapped")
            },
            colors = ButtonDefaults.elevatedButtonColors(
                contentColor = Color.Black,
                containerColor = Color.Green
            ),
            elevation = ButtonDefaults.buttonElevation(4.dp),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text("Elevated Button")
        }
    }
}

@Preview()
@Composable
private fun ButtonDemoPreview() {
    Scaffold(
        containerColor = Color.White
    ) {
        ButtonDemo()
    }
}