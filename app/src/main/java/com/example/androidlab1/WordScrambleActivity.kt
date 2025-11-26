package com.example.androidlab1

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import kotlin.random.Random

class WordScrambleActivity : AppCompatActivity() {

    private val words = listOf("android", "kotlin", "developer", "birthday", "scramble", "computer")
    private var currentWord = ""
    private lateinit var shuffled: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_word_scramble)

        val shuffledText = findViewById<TextView>(R.id.shuffledWordText)
        val guessEdit = findViewById<EditText>(R.id.guessEditText)
        val checkBtn = findViewById<Button>(R.id.checkBtn)
        val resultText = findViewById<TextView>(R.id.resultText)

        startNewRound()
        shuffledText.text = shuffled

        checkBtn.setOnClickListener {
            val guess = guessEdit.text.toString().trim().lowercase()
            if (guess.isEmpty()) return@setOnClickListener

            if (guess == currentWord) {
                resultText.text = "Правильно! Нове слово"
                startNewRound()
                shuffledText.text = shuffled
                guessEdit.text.clear()
            } else {
                resultText.text = "Невірно — спробуй ще"
            }
        }
    }

    private fun startNewRound() {
        currentWord = words[Random.nextInt(words.size)]
        shuffled = shuffleWord(currentWord)
    }

    private fun shuffleWord(word: String): String {
        val chars = word.toCharArray().toMutableList()
        for (i in chars.size - 1 downTo 1) {
            val j = Random.nextInt(i + 1)
            val tmp = chars[i]
            chars[i] = chars[j]
            chars[j] = tmp
        }
        val s = chars.joinToString("")
        return if (s == word && word.length > 1) shuffleWord(word) else s
    }
}
