package com.example.converterapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity // 👈 Это важно!

class MainActivity : AppCompatActivity() {

    private lateinit var input1: EditText
    private lateinit var input2: EditText
    private lateinit var resultText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        input1 = findViewById(R.id.editTextNumber1)
        input2 = findViewById(R.id.editTextNumber2)
        resultText = findViewById(R.id.textViewResult)

        findViewById<Button>(R.id.buttonAdd).setOnClickListener { calculate("+") }
        findViewById<Button>(R.id.buttonSubtract).setOnClickListener { calculate("-") }
        findViewById<Button>(R.id.buttonMultiply).setOnClickListener { calculate("*") }
        findViewById<Button>(R.id.buttonDivide).setOnClickListener { calculate("/") }

        findViewById<Button>(R.id.buttonToConversion).setOnClickListener {
            val intent = Intent(this, ConversionActivity::class.java)
            startActivity(intent)
        }
    }

    private fun calculate(operation: String) {
        val num1Str = input1.text.toString()
        val num2Str = input2.text.toString()

        if (num1Str.isEmpty() || num2Str.isEmpty()) {
            resultText.text = "Введите числа"
            return
        }

        try {
            val num1 = num1Str.toDouble()
            val num2 = num2Str.toDouble()
            val result = when (operation) {
                "+" -> num1 + num2
                "-" -> num1 - num2
                "*" -> num1 * num2
                "/" -> if (num2 != 0.0) num1 / num2 else Double.NaN
                else -> Double.NaN
            }

            if (result.isNaN()) {
                resultText.text = "Ошибка: деление на 0"
            } else {
                resultText.text = "Результат: $result"
            }

        } catch (e: NumberFormatException) {
            resultText.text = "Неверный формат числа"
        }
    }
}