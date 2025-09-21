package com.example.calcbuddy.UnderStandingState

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class stateViewModel : ViewModel() {

    private val stateOne = MutableStateFlow(0)
    val _stateOne = stateOne.asStateFlow()

    fun increment(){
       stateOne.value = stateOne.value+1
    }
    fun decrement(){
        if(stateOne.value>0) {
            stateOne.value = stateOne.value - 1
        }
    }
}