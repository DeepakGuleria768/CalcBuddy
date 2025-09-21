package com.example.calcbuddy.UnderStandingState

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.calcbuddy.ui.theme.CalcBuddyTheme

@Preview
@Composable
fun StateScreen(
    stateViewModel: stateViewModel = viewModel()
){
    CalcBuddyTheme(darkTheme = false) {
        // parent composable
        Column(
            modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            val viewModelState = stateViewModel._stateOne.collectAsStateWithLifecycle().value
            // child composable 1
            Text(
                text = "$viewModelState",
                fontSize = 24.sp
            )
            // child composable 2
            Button(onClick = {/*this is lambda*/stateViewModel.increment()}) { Text("Increment") }
            // child composable 3
            Button(onClick = {stateViewModel.decrement()}) { Text("Decrement") }

        }
    }
}