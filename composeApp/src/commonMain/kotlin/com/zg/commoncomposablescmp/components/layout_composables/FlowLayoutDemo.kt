package com.zg.commoncomposablescmp.components.layout_composables

import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import org.jetbrains.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FlowLayoutDemo(modifier: Modifier = Modifier) {
    // Flow Row
//    FlowRow(modifier = modifier) {
//        (1..30).toList().forEach {
//           Button(onClick = {}) {
//               Text("Number $it")
//           }
//       }
//    }

    // Flow Column
    FlowColumn(modifier = modifier) {
        (1..30).toList().forEach {
            Button(onClick = {}){
                Text("Number $it")
            }
        }
    }
}

@Preview()
@Composable
private fun FlowLayoutDemoPreview() {
    Surface(color = Color.White) {
        FlowLayoutDemo()
    }
}