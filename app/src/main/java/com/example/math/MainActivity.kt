package com.example.math
п
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etEpsilon = findViewById<EditText>(R.id.etEpsilon)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        btnCalculate.setOnClickListener {

            val inputText = etEpsilon.text.toString()

            // Проверка 1: поле не пустое
            if (inputText.isEmpty()) {
                Toast.makeText(this, "Введите значение ε!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Проверка 2: корректное число (с точкой, а не буквами)
            val epsilon = inputText.toDoubleOrNull()
            if (epsilon == null) {
                Toast.makeText(this, "Введите число, например 0.001!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Проверка 3: ε должно быть положительным
            if (epsilon <= 0) {
                Toast.makeText(this, "ε должно быть больше 0!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Вычисление суммы ряда
            var sum = 0.0
            var n = 1
            var term = 1.0
            var iterations = 0

            while (Math.abs(term) >= epsilon) {
                term = 1.0 / (n * n)
                sum += term
                n++
                iterations++
            }

            val lastTerm = 1.0 / ((n - 1) * (n - 1))

            // Красивый многострочный вывод
            tvResult.text = """
                Сумма: $sum
                Последнее слагаемое: $lastTerm
                Количество повторений: $iterations
            """.trimIndent()
        }
    }
}