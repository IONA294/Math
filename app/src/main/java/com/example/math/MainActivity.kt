package com.example.math

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etEpsilon = findViewById<EditText>(R.id.etEpsilon)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        // Обработчик клика на кнопку
        btnCalculate.setOnClickListener {

            // 1. Получаем ε из поля ввода
            val epsilon = etEpsilon.text.toString().toDouble()

            // 2. Переменные для вычислений
            var sum = 0.0          // накопленная сумма
            var n = 1              // номер слагаемого (1, 2, 3...)
            var term = 1.0         // текущее слагаемое = 1/n²
            var iterations = 0     // счётчик повторений цикла

            // 3. Цикл: пока слагаемое >= ε, продолжаем
            while (Math.abs(term) >= epsilon) {
                term = 1.0 / (n * n)   // вычисляем 1/n²
                sum += term            // прибавляем к сумме
                n++                    // следующий номер
                iterations++           // +1 итерация
            }

            // 4. Последнее добавленное слагаемое
            val lastTerm = 1.0 / ((n - 1) * (n - 1))

            // 5. Вывод результата
            tvResult.text = "Сумма: $sum\n" +
                    "Последнее слагаемое: $lastTerm\n" +
                    "Количество повторений: $iterations"
        }
    }
}