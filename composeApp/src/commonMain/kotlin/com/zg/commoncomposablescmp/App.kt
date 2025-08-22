package com.zg.commoncomposablescmp

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.zg.commoncomposablescmp.components.bottom_sheet.BottomSheetDemo
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    MaterialTheme {
        Scaffold(containerColor = Color.White) {
            BottomSheetDemo()
        }
    }
}