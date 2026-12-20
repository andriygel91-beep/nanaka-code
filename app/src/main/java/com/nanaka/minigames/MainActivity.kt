package com.nanaka.minigames

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private lateinit var layoutContainer: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        layoutContainer = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 32, 32, 32)
        }
        
        showGameMenu()
        setContentView(layoutContainer)
    }

    private fun showGameMenu() {
        layoutContainer.removeAllViews()

        val title = TextView(this).apply {
            text = "Міні-ігри Nanaka"
            textSize = 24f
            setPadding(0, 0, 0, 32)
        }
        layoutContainer.addView(title)

        val btnGuess = Button(this).apply {
            text = "Вгадай число"
            setOnClickListener { startGuessGame() }
        }
        layoutContainer.addView(btnGuess)

        val btnClicker = Button(this).apply {
            text = "Клік-тест"
            setOnClickListener { startClickerGame() }
        }
        layoutContainer.addView(btnClicker)

        val btnRps = Button(this).apply {
            text = "Камінь, ножиці, папір"
            setOnClickListener { startRpsGame() }
        }
        layoutContainer.addView(btnRps)
    }

    private fun addBackToMenuButton() {
        val btnBack = Button(this).apply {
            text = "← Назад в меню"
            setOnClickListener { showGameMenu() }
        }
        layoutContainer.addView(btnBack)
    }

    // Гра 1: Вгадай число
    private fun startGuessGame() {
        layoutContainer.removeAllViews()
        val target = Random.nextInt(1, 10)

        val tvInfo = TextView(this).apply {
            text = "Вгадай число від 1 до 9"
            textSize = 18f
        }
        layoutContainer.addView(tvInfo)

        val etInput = EditText(this).apply {
            hint = "Введіть число"
            inputType = android.text.InputType.TYPE_CLASS_NUMBER
        }
        layoutContainer.addView(etInput)

        val btnSubmit = Button(this).apply {
            text = "Перевірити"
            setOnClickListener {
                val inputStr = etInput.text.toString()
                if (inputStr.isNotEmpty()) {
                    val guess = inputStr.toInt()
                    if (guess == target) {
                        tvInfo.text = "Вітаю! Ви вгадали число $target!"
                    } else if (guess < target) {
                        tvInfo.text = "Занадто мало! Спробуйте ще."
                    } else {
                        tvInfo.text = "Занадто багато! Спробуйте ще."
                    }
                }
            }
        }
        layoutContainer.addView(btnSubmit)
        addBackToMenuButton()
    }

    // Гра 2: Клік-тест
    private fun startClickerGame() {
        layoutContainer.removeAllViews()
        var count = 0
        var timeLeft = 5
        var isRunning = true

        val tvScore = TextView(this).apply {
            text = "Кліків: 0"
            textSize = 20f
        }
        layoutContainer.addView(tvScore)

        val tvTimer = TextView(this).apply {
            text = "Час: 5с"
            textSize = 18f
        }
        layoutContainer.addView(tvTimer)

        val btnClick = Button(this).apply {
            text = "НАТИСКАЙ!"
            textSize = 22f
            setOnClickListener {
                if (isRunning) {
                    count++
                    tvScore.text = "Кліків: $count"
                }
            }
        }
        layoutContainer.addView(btnClick)

        val handler = android.os.Handler(mainLooper)
        val runnable = object : Runnable {
            override fun run() {
                if (timeLeft > 0) {
                    timeLeft--
                    tvTimer.text = "Час: ${timeLeft}с"
                    handler.postDelayed(this, 1000)
                } else {
                    isRunning = false
                    btnClick.isEnabled = false
                    tvTimer.text = "Час вийшов! Ваш результат: $count кліків"
                }
            }
        }
        handler.postDelayed(runnable, 1000)

        addBackToMenuButton()
    }

    // Гра 3: Камінь, ножиці, папір
    private fun startRpsGame() {
        layoutContainer.removeAllViews()

        val tvResult = TextView(this).apply {
            text = "Оберіть свій варіант:"
            textSize = 18f
        }
        layoutContainer.addView(tvResult)

        val options = listOf("Камінь", "Ножиці", "Папір")

        options.forEach { choice ->
            val btn = Button(this).apply {
                text = choice
                setOnClickListener {
                    val botChoice = options.random()
                    val result = when {
                        choice == botChoice -> "Нічия! Обидва обрали $choice"
                        (choice == "Камінь" && botChoice == "Ножиці") ||
                        (choice == "Ножиці" && botChoice == "Папір") ||
                        (choice == "Папір" && botChoice == "Камінь") -> "Перемога! Ви обрали $choice, а бот — $botChoice"
                        else -> "Поразка! Ви обрали $choice, а бот — $botChoice"
                    }
                    tvResult.text = result
                }
            }
            layoutContainer.addView(btn)
        }

        addBackToMenuButton()
    }
}
