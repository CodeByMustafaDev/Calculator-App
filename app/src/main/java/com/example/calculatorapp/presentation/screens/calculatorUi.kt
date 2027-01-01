package com.example.calculatorapp.presentation.screens
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun CalculatorUi(viewModel: CalculatorViewModel= viewModel()){
    val buttons = listOf(
        "AC", "±", "%", "÷",
        "7", "8", "9", "×",
        "4", "5", "6", "−",
        "1", "2", "3", "+",
        "0", ".", "⌫", "="
    )
    Box(
        modifier= Modifier
            .fillMaxSize()
            .background(Color.LightGray),
    ){
        Column(
            modifier= Modifier
                .fillMaxSize()
                .padding(8.dp)
                .safeDrawingPadding(),

            verticalArrangement = Arrangement.Bottom
        )
        {
            Box(
                modifier= Modifier
                    .fillMaxWidth()
                    .height(250.dp)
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
            Spacer(modifier= Modifier.padding(10.dp))
            LazyVerticalGrid(
                columns = GridCells.Fixed(4),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                items(buttons) { button ->

                    val buttonColor = when (button) {
                        "AC" -> Color.Red
                        "±", "%" -> Color(0xFF607D8B)
                        "⌫" -> Color.Black
                        "÷", "×", "−", "+" -> Color(0xFFFF9800)
                        "=" -> Color(0xFF4CAF50)
                        else -> Color.DarkGray
                    }

                    Button(
                        onClick = {
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(1.1f),
                        shape = RoundedCornerShape(25.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = buttonColor,
                            contentColor = Color.White
                        )
                    ) {
                        Text(
                            text = button,
                            fontSize = 27.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Serif
                        )
                    }
                }
            }
        }
    }
}
