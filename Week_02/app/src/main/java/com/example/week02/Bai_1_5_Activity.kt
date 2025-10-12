package com.example.week02

import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import java.text.DecimalFormat

class Bai_1_5_Activity : AppCompatActivity() {

    private lateinit var txtResult: TextView
    private var currentInput = ""
    private var operator = ""
    private var firstNumber = 0.0
    private var secondNumber = 0.0
    private var isNewOp = true
    private val formatter = DecimalFormat("#,###.########")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_bai1_5)

        txtResult = findViewById(R.id.txtResult)

        val buttons = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3,
            R.id.btn4, R.id.btn5, R.id.btn6, R.id.btn7,
            R.id.btn8, R.id.btn9, R.id.btnDot
        )

        for (id in buttons) {
            findViewById<Button>(id).setOnClickListener { numberEvent(it as Button) }
        }

        findViewById<Button>(R.id.btnPlus).setOnClickListener { operatorEvent("+") }
        findViewById<Button>(R.id.btnMinus).setOnClickListener { operatorEvent("-") }
        findViewById<Button>(R.id.btnMul).setOnClickListener { operatorEvent("*") }
        findViewById<Button>(R.id.btnDiv).setOnClickListener { operatorEvent("/") }

        findViewById<Button>(R.id.btnEqual).setOnClickListener { equalEvent() }
        findViewById<Button>(R.id.btnC).setOnClickListener { clearEvent() }
    }

    private fun numberEvent(btn: Button) {
        if (isNewOp) {
            txtResult.text = ""
            currentInput = ""
            isNewOp = false
        }

        val value = btn.text.toString()
        if (value == "." && currentInput.contains(".")) return
        currentInput += value
        val cleanValue = currentInput.replace(",", "")
        val num = cleanValue.toDoubleOrNull()
        txtResult.text = if (num != null) formatter.format(num) else currentInput
    }

    private fun operatorEvent(op: String) {
        operator = op
        firstNumber = currentInput.replace(",", "").toDoubleOrNull() ?: 0.0
        isNewOp = true
    }

    private fun equalEvent() {
        secondNumber = currentInput.replace(",", "").toDoubleOrNull() ?: 0.0
        val result = when (operator) {
            "+" -> firstNumber + secondNumber
            "-" -> firstNumber - secondNumber
            "*" -> firstNumber * secondNumber
            "/" -> if (secondNumber != 0.0) firstNumber / secondNumber else Double.NaN
            else -> secondNumber
        }

        txtResult.text = if (result.isNaN()) "Error" else formatter.format(result)
        currentInput = result.toString()
        isNewOp = true
    }

    private fun clearEvent() {
        txtResult.text = "0"
        currentInput = ""
        operator = ""
        firstNumber = 0.0
        secondNumber = 0.0
        isNewOp = true
    }
}