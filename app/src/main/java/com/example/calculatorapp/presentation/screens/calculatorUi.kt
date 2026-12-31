package com.example.calculatorapp.presentation.screens
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CalculatorUi(modifier: Modifier= Modifier){
    Box(
        modifier= Modifier
            .fillMaxSize()
            .background(Color.LightGray),
    ){
        Column(
            modifier=modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .background(Color.Red),

        )
        {
            Box(
                modifier= Modifier
                    .fillMaxWidth()
                    .height(350.dp)
                    .background(Color.Blue)
            ) {
                Text(
                    text = "77+88",
                    fontSize = 60.sp,
                    modifier= Modifier.align(Alignment.TopEnd)
                )
                Text(
                    text = "0",
                    fontSize = 80.sp,
                    modifier= Modifier.align(Alignment.BottomEnd)
                )
            }
        }
    }
}


@Preview(showSystemUi = true, showBackground = true, device = "id:pixel_6_pro")
@Composable
private fun CalculatorUiPreview(){
    CalculatorUi()
}