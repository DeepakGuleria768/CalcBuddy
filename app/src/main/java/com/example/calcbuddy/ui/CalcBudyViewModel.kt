package com.example.calcbuddy.ui

import androidx.compose.material3.SheetState
import androidx.lifecycle.ViewModel
import com.example.calcbuddy.CardState
import com.example.calcbuddy.TextFieldOneState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import net.objecthunter.exp4j.ExpressionBuilder


class CalcBudyViewModel : ViewModel() {

   private  val tOneState  = MutableStateFlow(TextFieldOneState())
    val _tOneState = tOneState.asStateFlow()


    private val cardState = MutableStateFlow(CardState())
    val _cardState = cardState.asStateFlow()




    fun onValueChangeOne(newValue:String){
        tOneState.update { content ->
            val currentText = content.value
            val lastCharacter = currentText.lastOrNull()// Returns null if the string is empty
            val newCharacter = newValue// Assuming newValue is a single character
            // 1. New Check: Prevent operator at the beginning (except for a minus sign)
            if (currentText.isEmpty() && isOperator(newCharacter) && newCharacter != "-") {
                return@update content // you are getting out of the update function scope
            }
            // this logic for consecutive occurrence of the operators
            if (lastCharacter != null && isOperator(lastCharacter.toString()) && isOperator(newCharacter)) {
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
        cardState.update { value->
            value.copy(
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
    fun isOperator(operator: String):Boolean{
          return operator in setOf("+","-", "X", "/",".","%")
    }
    fun convertDegreesToRadians(expression: String): String {
        var expr = expression
        val functions = listOf("sin", "cos", "tan", "cot", "sec", "cosec")
        for (func in functions) {
            expr = expr.replace(Regex("$func\\(([^)]+)\\)")) { match ->
                "${func}(${match.groupValues[1]}*pi/180)"
            }
        }
        return expr
    }
    /**
     * This is the core function called when the user wants to evaluate the expression.
     * It triggers the evaluation and updates the result state.
     */
    fun onEqualClick(){
        val expressionToEvaluate:String = tOneState.value.value
        // convert the radians to degree like in cos(90 degree not 90 radian)
        val expressionInRadians = convertDegreesToRadians(expressionToEvaluate)
        val result = evaluateExpression(expression = expressionInRadians)
        cardState.update { value->
            value.copy(
                value = result
            )
        }
    }

    /**
     * A private helper function to evaluate a mathematical expression string.
     * This logic is now encapsulated within the ViewModel, making it easier to test.
     *
     * @param expression The expression string to evaluate.
     * @return The result as a String, or an error message.
     */
    private fun evaluateExpression(expression:String):String{
       if(expression.isBlank()){
           return ""
       }
      return  try {
         val sanitizedExpression = expression.replace('X','*')
            val exp = ExpressionBuilder(sanitizedExpression).variable("pi").build()
          exp.setVariable("pi", Math.PI)
            val result = exp.evaluate()
          // Check if the result is a whole number (no fractional part)
          if (result % 1.0 == 0.0) {
              // If it's a whole number, convert it to a Long to remove the decimal.
              // We use toLong() to avoid issues with large numbers.
              result.toLong().toString()
          } else {
              // If it has a decimal part, return the result as a string.
              result.toString()
          }
        }catch (e: Exception){
           "error"
        }
    }
}