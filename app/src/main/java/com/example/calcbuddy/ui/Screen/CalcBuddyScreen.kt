package com.example.calcbuddy.ui.Screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.Divider
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.InterceptPlatformTextInput
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.calcbuddy.ui.CalcBudyViewModel
import kotlinx.coroutines.awaitCancellation

@OptIn(ExperimentalMaterial3Api::class)
@Preview
@Composable
fun CalcBudyScreen(
    calcBudyViewModel: CalcBudyViewModel = viewModel()
) {
    val stateOne = calcBudyViewModel._tOneState.collectAsStateWithLifecycle().value
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "CalcBuddy",
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color(0xffffffff),
                        fontSize = 20.sp

                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xff221d10)
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues = paddingValues),
            verticalArrangement = Arrangement.Center
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.5f)
                    .background(Color(0xff221d10)),
                verticalArrangement = Arrangement.Center
            ) {
                DisableSoftKeyBoard {
                    TextFieldOne(
                        state = stateOne.value,
                        viewModel = calcBudyViewModel
                    )
                }
                OutputCard()
            }
            HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .background(Color(0xff221d10)),
                verticalArrangement = Arrangement.Center
            )
            {
                // here comes your all buttons
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.padding(vertical = 10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceAround
                    ) {
                        MyCircularButtons(
                            buttonValues = "C",
                            buttonColors = Color(0xff615024),
                            buttonValueColor = Color(0xffeec351),
                            onButtonClicked = {it->
                                calcBudyViewModel.ClearLastOne()
                            }
                        )
                        MyCircularButtons(
                            buttonValues = "AC",
                            buttonColors = Color(0xff615024),
                            buttonValueColor = Color(0xffeec351),
                            onButtonClicked = {it->
                                calcBudyViewModel.AllClear()
                            }
                        )
                        MyCircularButtons(
                            buttonValues = "%",
                            buttonColors = Color(0xff615024),
                            buttonValueColor = Color(0xffeec351),
                            onButtonClicked = {it->
                                calcBudyViewModel.onValueChangeOne(newValue = it)
                            }
                        )
                        MyCircularButtons(
                            buttonValues = "/",
                            buttonColors = Color(0xfff4c753),
                            buttonValueColor = Color(0xffffffff),
                            onButtonClicked = {it->
                                calcBudyViewModel.onValueChangeOne(newValue = it)
                            }
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceAround
                    ) {
                        MyCircularButtons(
                            buttonValues = "7",
                            buttonColors = Color(0xff374151),
                            buttonValueColor = Color(0xffffffff),
                            onButtonClicked = {it->
                                calcBudyViewModel.onValueChangeOne(newValue = it)
                            }
                        )
                        MyCircularButtons(
                            buttonValues = "8",
                            buttonColors = Color(0xff374151),
                            buttonValueColor = Color(0xffffffff),
                            onButtonClicked = {it->
                                calcBudyViewModel.onValueChangeOne(newValue = it)
                            }
                        )
                        MyCircularButtons(
                            buttonValues = "9",
                            buttonColors = Color(0xff374151),
                            buttonValueColor = Color(0xffffffff),
                            onButtonClicked = {it->
                                calcBudyViewModel.onValueChangeOne(newValue = it)
                            }
                        )
                        MyCircularButtons(
                            buttonValues = "X",
                            buttonColors = Color(0xfff4c753),
                            buttonValueColor = Color(0xffffffff),
                            onButtonClicked = {it->
                                calcBudyViewModel.onValueChangeOne(newValue = it)
                            }
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceAround
                    ) {
                        MyCircularButtons(
                            buttonValues = "4",
                            buttonColors = Color(0xff374151),
                            buttonValueColor = Color(0xffffffff),
                            onButtonClicked = {it->
                                calcBudyViewModel.onValueChangeOne(newValue = it)
                            }
                        )
                        MyCircularButtons(
                            buttonValues = "5",
                            buttonColors = Color(0xff374151),
                            buttonValueColor = Color(0xffffffff),
                            onButtonClicked = {it->
                                calcBudyViewModel.onValueChangeOne(newValue = it)
                            }
                        )
                        MyCircularButtons(
                            buttonValues = "6",
                            buttonColors = Color(0xff374151),
                            buttonValueColor = Color(0xffffffff),
                            onButtonClicked = {it->
                                calcBudyViewModel.onValueChangeOne(newValue = it)
                            }
                        )
                        MyCircularButtons(
                            buttonValues = "-",
                            buttonColors = Color(0xfff4c753),
                            buttonValueColor = Color(0xffffffff),
                            onButtonClicked = {it->
                                calcBudyViewModel.onValueChangeOne(newValue = it)
                            }
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceAround
                    ) {
                        MyCircularButtons(
                            buttonValues = "1",
                            buttonColors = Color(0xff374151),
                            buttonValueColor = Color(0xffffffff),
                            onButtonClicked = {it->
                                calcBudyViewModel.onValueChangeOne(newValue = it)
                            }
                        )
                        MyCircularButtons(
                            buttonValues = "2",
                            buttonColors = Color(0xff374151),
                            buttonValueColor = Color(0xffffffff),
                            onButtonClicked = {it->
                                calcBudyViewModel.onValueChangeOne(newValue = it)
                            }
                        )
                        MyCircularButtons(
                            buttonValues = "3",
                            buttonColors = Color(0xff374151),
                            buttonValueColor = Color(0xffffffff),
                            onButtonClicked = {it->
                                calcBudyViewModel.onValueChangeOne(newValue = it)
                            }
                        )
                        MyCircularButtons(
                            buttonValues = "+",
                            buttonColors = Color(0xfff4c753),
                            buttonValueColor = Color(0xffffffff),
                            onButtonClicked = {it->
                                calcBudyViewModel.onValueChangeOne(newValue = it)
                            }
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceAround
                    ) {
                        MyCircularButtons(
                            buttonValues = "0",
                            buttonColors = Color(0xff374151),
                            buttonValueColor = Color(0xffffffff),
                            onButtonClicked = {it->
                                calcBudyViewModel.onValueChangeOne(newValue = it)
                            }
                        )
                        MyCircularButtons(
                            buttonValues = ".",
                            buttonColors = Color(0xff374151),
                            buttonValueColor = Color(0xffffffff),
                            onButtonClicked = {it->
                                calcBudyViewModel.onValueChangeOne(newValue = it)
                            }
                        )
                        MyCircularButtons(
                            buttonValues = "N",
                            buttonColors = Color(0xff615024),
                            buttonValueColor = Color(0xffeec351),
                            onButtonClicked = {it->
                                calcBudyViewModel.onValueChangeOne(newValue = it)
                            }
                        )
                        MyCircularButtons(
                            buttonValues = "=",
                            buttonColors = Color(0xfff4c753),
                            buttonValueColor = Color(0xffffffff),
                            onButtonClicked = {it->
                                calcBudyViewModel.onValueChangeOne(newValue = it)
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun TextFieldOne(state: String,viewModel: CalcBudyViewModel) {
    TextField(
        value = state,
        onValueChange = { viewModel.onValueChangeOne(newValue = it) },
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp)
            .height(80.dp),
        placeholder = { Text("operands") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        colors = TextFieldDefaults.colors(
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            focusedContainerColor = Color(0xff221d10),
            unfocusedContainerColor = Color(0xff221d10),
            cursorColor = Color(0xff9299a3)
        ),
        textStyle = MaterialTheme.typography.titleLarge.copy(
            fontSize = 40.sp,
            color = Color(0xff9299a3)
        )

    )
}

@Composable
fun OutputCard() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xff221d10)
        )
    ) {
        Text(
            "0",
            modifier = Modifier,
            style = MaterialTheme.typography.headlineLarge,
            fontSize = 70.sp,
            color = Color(0xfffefefe)
        )
    }
}

// create button composable here
@Composable
fun MyCircularButtons(
    buttonValues: String,
    buttonColors: Color,
    buttonValueColor: Color,
    onButtonClicked:(String)->Unit

) {
    Button(
        onClick = {onButtonClicked(buttonValues)} ,
        shape = CircleShape,
        modifier = Modifier.size(85.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = buttonColors,
            contentColor = buttonValueColor
        )
    ) {
        Text(
            text = buttonValues,
            fontSize = 20.sp,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun DisableSoftKeyBoard(
    // default disable of the keyboard is true
    disable: Boolean = true,
    conent: @Composable () -> Unit
) {
    /**
     * This is the magic wrapper from Compose UI. It "intercepts" (catches) any requests from your UI (like a text field)
     * to start text input (which would show the keyboard).
     * It creates a scope where it can override how the platform (Android) handles keyboard requests for anything inside content.
     * Params here:
     *
     * interceptor = { request, nextHandler -> ... }: A suspend lambda (coroutine-friendly) that decides
     * what to do with input requests. request is the details of what the text field wants (like editor info).
     * nextHandler is the "next in line" to handle it (usually the system keyboard service).
     * content = content: Just passes your UI lambdas down to be rendered.
     */
    InterceptPlatformTextInput(
        interceptor = { request, nextHandler ->
            if (!disable) {
                nextHandler.startInputMethod(request = request)
            } else {
                /**
                 * This suspends the coroutine forever until it's cancelled (e.g., when the UI recomposes,
                 * the screen changes, or focus is lost). It never starts the keyboard, so no popup! But
                 * it keeps the input "session" alive in a waiting state, which prevents errors or weird
                 * behavior. It's like saying, "Hold on, don't do anything until I tell you to stop."
                 */

                /**
                 * when the composable goes away, the coroutine gets cancelled automatically, cleaning up nicely.
                 */
                awaitCancellation()
            }
        },
        content = conent
    )
}