package com.example.calcbuddy

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.max
import androidx.compose.ui.unit.sp

@Composable
fun ResponsiveBox(){
   BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
       // max height and maximalist give you the max height and width available for the box with constraints
       val maxWidth = this.maxWidth
       val maxHeight = this.maxHeight

       Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
           Text("Max width is $maxWidth and maxheight is $maxHeight")
       }
   }
}

@Composable
//If the width is less than 300dp, the text size is small; otherwise, it's larger.
//The layout dynamically adapts based on the screen size.
fun AdaptiveTextSizeBox(){
    BoxWithConstraints (modifier = Modifier.fillMaxSize()){
        val textSize = if(maxWidth<300.dp) 16.sp else 34.sp
        Text(
            text = "Hello Jetpack Compose!",
            fontSize = textSize,
            modifier = Modifier.align(Alignment.Center)
        )
    }
}


@Composable
// DynamicLayouts
fun DynamicLayouts(){
    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        if(maxWidth<300.dp){
            //vertical layout
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Small Screen: Vertical Layout")
                Button(onClick = {}) {
                    Text("Button 1")
                }
                Button(onClick = {}) {
                    Text("Button 2")
                }
            }
        }else{
            Row(
                modifier = Modifier.fillMaxSize(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text("Large Screen: Horizontal Layout")
                Button(onClick = {}) {
                    Text("Button 1")
                }
                Button(onClick = {}) {
                    Text("Button 2")
                }
            }
        }
    }
}


@Preview(heightDp = 941 , widthDp = 200)
@Composable
fun MyPreview(){
    DynamicLayouts()
}