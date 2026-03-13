package com.example.calculator

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calculator.ui.theme.Orange

@Composable
fun Calculator() {
    var display by remember { mutableStateOf("0") }
    var firstNumber by remember { mutableStateOf(0.0) }
    var operation by remember { mutableStateOf("") }
    var newNumber by remember { mutableStateOf(true) }

    fun onDigitClick(digit: String) {
        if (digit == ".") {
            if (display.contains(".") && !newNumber) return
            display = if (newNumber) "0." else display + "."
        } else {
            display = if (newNumber || display == "0") digit else display + digit
        }
        newNumber = false
    }

    fun onOperationClick(op: String) {
        try {
            firstNumber = display.toDouble()
            operation = when(op) {
                "÷" -> "/"
                "×" -> "*"
                else -> op
            }
            newNumber = true
        } catch (e: NumberFormatException) {
            display = "Error"
        }
    }

    fun onEqualsClick() {
        try {
            val secondNumber = display.toDouble()
            val result = when(operation) {
                "+" -> firstNumber + secondNumber
                "-" -> firstNumber - secondNumber
                "*" -> firstNumber * secondNumber
                "/" -> if (secondNumber != 0.0) firstNumber / secondNumber else Double.NaN
                else -> secondNumber
            }
            display = if (result.isNaN()) {
                "Error"
            } else if (result == result.toInt().toDouble()) {
                result.toInt().toString()
            } else {
                result.toString()
            }
            newNumber = true
        } catch (e: Exception) {
            display = "Error"
        }
    }

    fun onClearClick() {
        display = "0"
        firstNumber = 0.0
        operation = ""
        newNumber = true
    }

    fun onBackspaceClick() {
        if (display.isNotEmpty() && display != "0" && display != "Error") {
            display = if (display.length > 1) {
                display.dropLast(1)
            } else {
                "0"
            }
        }
    }

    Column(
        modifier = Modifier.fillMaxWidth().background(Color.DarkGray).padding(top = 350.dp)
    ) {
        Text(
            text = display,
            fontSize = 52.sp,
            modifier = Modifier
                .padding(start = 30.dp)
                .fillMaxWidth()
                .padding(vertical = 16.dp),
            color = Color.White
        )

        Column(
            modifier = Modifier.background(Color.Black).padding(top = 20.dp).fillMaxSize()
        ) {

            Row(
                modifier = Modifier.fillMaxWidth()
            ) {
                CalculatorButton("7", modifier = Modifier.weight(1f)) { onDigitClick("7") }
                CalculatorButton("8", modifier = Modifier.weight(1f)) { onDigitClick("8") }
                CalculatorButton("9", modifier = Modifier.weight(1f)) { onDigitClick("9") }
                CalculatorButton("÷", modifier = Modifier.weight(1f)) { onOperationClick("÷") }
            }

        Row {
            CalculatorButton("4") { onDigitClick("4") }
            CalculatorButton("5") { onDigitClick("5") }
            CalculatorButton("6") { onDigitClick("6") }
            CalculatorButton("×") { onOperationClick("×") }
        }

        Row {
            CalculatorButton("1") { onDigitClick("1") }
            CalculatorButton("2") { onDigitClick("2") }
            CalculatorButton("3") { onDigitClick("3") }
            CalculatorButton("-") { onOperationClick("-") }
        }

        Row {
            CalculatorButton("0") { onDigitClick("0") }
            CalculatorButton(".") { onDigitClick(".") }
            CalculatorButton("C") { onClearClick() }
            CalculatorButton("+") { onOperationClick("+") }
        }

        Row {
        CalculatorButtonCol("=", modifier = Modifier) { onEqualsClick() }
        ClearButton("<") { onBackspaceClick() }
        }
    }}
}

@Composable
fun CalculatorButton(
    text: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .padding(6.dp).width(90.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Black
        )
    ) {
        Text(text, fontSize = 36.sp, color = Color.White)
    }
}

@Composable
fun CalculatorButtonCol(
    text: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
){
    Button(
        onClick = onClick,
        modifier = Modifier
            .padding(top = 7.dp, start = 30.dp).width(280.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Orange
        )
    ) {
        Text(text, fontSize = 36.sp, color = Color.White)
    }
}

@Composable
fun ClearButton(
    text: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
){
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = Orange
        ),
        modifier = Modifier
            .padding(top = 7.dp, start = 15.dp)
    ) {
        Text(text, fontSize = 36.sp, color = Color.White)
    }
}