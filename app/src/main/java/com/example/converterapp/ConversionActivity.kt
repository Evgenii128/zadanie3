package com.example.converterapp

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ConversionActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_conversion)

        // Градусы → Радианы
        findViewById<Button>(R.id.btnCalcDegrees).setOnClickListener {
            convertDegrees(findViewById(R.id.editDegrees), findViewById(R.id.textRadians))
        }

        // Километры → Мили
        findViewById<Button>(R.id.btnCalcKm).setOnClickListener {
            convertKm(findViewById(R.id.editKm), findViewById(R.id.textMiles))
        }

        // Метры → Футы
        findViewById<Button>(R.id.btnCalcMeters).setOnClickListener {
            convertMeters(findViewById(R.id.editMeters), findViewById(R.id.textFeet))
        }

        // Десятичное → Шестнадцатеричное
        findViewById<Button>(R.id.btnCalcHex).setOnClickListener {
            convertToHex(findViewById(R.id.editDec), findViewById(R.id.textHex))
        }

        // Десятичное → Двоичное
        findViewById<Button>(R.id.btnCalcBinary).setOnClickListener {
            convertToBinary(findViewById(R.id.editDec2), findViewById(R.id.textBinary))
        }

        // Кнопка «Калькулятор» — возврат на первый экран
        findViewById<Button>(R.id.btnToCalculator).setOnClickListener {
            finish() // Закрываем текущий экран, возвращаемся к предыдущему
        }
    }

    private fun convertDegrees(input: EditText, output: TextView) {
        val degreesStr = input.text.toString()
        if (degreesStr.isEmpty()) {
            output.text = ""
            return
        }
        try {
            val degrees = degreesStr.toDouble()
            val radians = degrees * Math.PI / 180.0
            output.text = radians.toString()
        } catch (e: NumberFormatException) {
            output.text = "Ошибка"
        }
    }

    private fun convertKm(input: EditText, output: TextView) {
        val kmStr = input.text.toString()
        if (kmStr.isEmpty()) {
            output.text = ""
            return
        }
        try {
            val km = kmStr.toDouble()
            val miles = km * 0.62
            output.text = miles.toString()
        } catch (e: NumberFormatException) {
            output.text = "Ошибка"
        }
    }

    private fun convertMeters(input: EditText, output: TextView) {
        val metersStr = input.text.toString()
        if (metersStr.isEmpty()) {
            output.text = ""
            return
        }
        try {
            val meters = metersStr.toDouble()
            val feet = meters * 3.28
            output.text = feet.toString()
        } catch (e: NumberFormatException) {
            output.text = "Ошибка"
        }
    }

    private fun convertToHex(input: EditText, output: TextView) {
        val decStr = input.text.toString()
        if (decStr.isEmpty()) {
            output.text = ""
            return
        }
        try {
            val dec = decStr.toInt()
            val hex = Integer.toHexString(dec).uppercase()
            output.text = hex
        } catch (e: NumberFormatException) {
            output.text = "Ошибка"
        }
    }

    private fun convertToBinary(input: EditText, output: TextView) {
        val decStr = input.text.toString()
        if (decStr.isEmpty()) {
            output.text = ""
            return
        }
        try {
            val dec = decStr.toInt()
            val binary = Integer.toBinaryString(dec).uppercase()
            output.text = binary
        } catch (e: NumberFormatException) {
            output.text = "Ошибка"
        }
    }
}