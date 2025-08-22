package com.zg.commoncomposablescmp.components.layout_composables

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun BoxDemo(modifier: Modifier = Modifier) {

    // With default alignments (Similar to Stack + Align widget)
//    Box(modifier = modifier.fillMaxSize()){
//        Text("Top Left Text", modifier = Modifier.align(Alignment.TopStart))
//
//        Text("Top Right Text", modifier = Modifier.align(Alignment.TopEnd))
//
//        Text("Center Text", modifier = Modifier.align(Alignment.Center))
//
//        Text("Bottom Left Text", modifier = Modifier.align(Alignment.BottomStart))
//
//        Text("Bottom Right Text", modifier = Modifier.align(Alignment.BottomEnd))
//    }

    // With precise positioning (Similar to Stack + Positioned widget)
    Box(modifier = modifier.fillMaxSize()) {
        Text("Top Left Text", modifier = Modifier.offset(x = 16.dp, y = 16.dp))

        Text("Top Right Text", modifier = Modifier
            .align(Alignment.TopEnd)
            .offset(x = (-16).dp, y = 45.dp))

        Text("Center Text", modifier = Modifier.align(Alignment.Center))

        Text("Bottom Left Text", modifier = Modifier
            .align(Alignment.BottomStart)
            .offset(x = 16.dp, y = (-88).dp))

        Text("Bottom Right Text", modifier = Modifier
            .align(Alignment.BottomEnd)
            .offset(x = (-55).dp, y = (-32).dp))
    }
}

@Preview()
@Composable
private fun BoxDemoPreview() {
    Surface(color = Color.White) {
        BoxDemo()
    }
}