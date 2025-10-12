package com.example.week02

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Bai_1_3_Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_bai1_3)

        val edtA = findViewById<EditText>(R.id.edtA)
        val edtB = findViewById<EditText>(R.id.edtB)
        val txtResult = findViewById<TextView>(R.id.txtResult)

        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnSub = findViewById<Button>(R.id.btnSub)
        val btnMul = findViewById<Button>(R.id.btnMul)
        val btnDiv = findViewById<Button>(R.id.btnDiv)

        btnAdd.setOnClickListener {
            calculate(edtA, edtB, txtResult, "+")
        }
        btnSub.setOnClickListener {
            calculate(edtA, edtB, txtResult, "-")
        }
        btnMul.setOnClickListener {
            calculate(edtA, edtB, txtResult, "*")
        }
        btnDiv.setOnClickListener {
            calculate(edtA, edtB, txtResult, "/")
        }
    }

    private fun calculate(a: EditText, b: EditText, result: TextView, op: String) {
        try {
            val numA = a.text.toString().toInt()
            val numB = b.text.toString().toInt()

            val output = when (op) {
                "+" -> numA + numB
                "-" -> numA - numB
                "*" -> numA * numB
                "/" -> if (numB.toInt() != 0.toInt()) numA / numB else Double.NaN
                else -> 0.0
            }

            result.text = "$numA $op $numB = $output"
        } catch (e: Exception) {
            Toast.makeText(this, "Vui lòng nhập đúng định dạng số!", Toast.LENGTH_SHORT).show()
        }
    }
}