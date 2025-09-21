package com.example.calcbuddy.ui

import androidx.lifecycle.ViewModel
import com.example.calcbuddy.TextFieldOneState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CalcBudyViewModel : ViewModel() {

   private  val tOneState  = MutableStateFlow(TextFieldOneState())
    val _tOneState = tOneState.asStateFlow()


    fun onValueChangeOne(newValue:String){
        tOneState.update { content ->
            val currentText = content.value
            val lastCharacter = currentText.lastOrNull()// Returns null if the string is empty
            val newCharacter = newValue.single()// Assuming newValue is a single character
            // 1. New Check: Prevent operator at the beginning (except for a minus sign)
            if (currentText.isEmpty() && isOperator(newCharacter) && newCharacter != '-') {
                return@update content // you are getting out of the update function scope
            }
            // this logic for consecutive occurrence of the operators
            if (lastCharacter != null && isOperator(lastCharacter) && isOperator(newCharacter)) {
                // If the last character is an operator and the new character is also an operator,
                // do not update the state. We simply return the current content.
                content
            } else {
                // In all other cases (e.g., digit followed by operator, or operator followed by digit,
                // or two digits), append the new character.
                content.copy(
                    // otherwise update the current value with the newValue
                    value = currentText+newValue
                )
            }
        }
    }

    fun AllClear(){
        tOneState.update { content->
            content.copy(
                value = ""
            )
        }
    }

    fun ClearLastOne(){
        tOneState.update { content->
            content.copy(
                value = content.value.dropLast(1)
            )
        }
    }


    // i create this function to check that is my last written character is operator or not
    fun isOperator(operator: Char):Boolean{
          return operator in setOf('+', '-', 'X', '/','.','%')
    }
}