package ru.et203.task2

import android.app.Activity
import android.os.Bundle
import android.widget.*
import android.view.inputmethod.InputMethodManager

class MainActivity : Activity() {
    private lateinit var face: ImageView
    private lateinit var message: TextView
    private var answer = 0
    private var user = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val name = findViewById<EditText>(R.id.name)
        val mood = findViewById<RadioGroup>(R.id.mood)
        face = findViewById(R.id.face)
        message = findViewById(R.id.message)
        user = savedInstanceState?.getString("user") ?: ""
        answer = savedInstanceState?.getInt("answer") ?: 0
        if (answer != 0) display()

        findViewById<Button>(R.id.reply).setOnClickListener {
            val input = name.text.toString().trim()
            if (input.isEmpty()) {
                name.error = getString(R.string.missing_name)
                return@setOnClickListener
            }
            if (mood.checkedRadioButtonId == -1) {
                Toast.makeText(this, R.string.missing_mood, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            user = input
            answer = mood.checkedRadioButtonId
            getSystemService(InputMethodManager::class.java).hideSoftInputFromWindow(name.windowToken, 0)
            display()
        }
    }

    private fun display() {
        val (image, text, label) = when (answer) {
            R.id.good -> Triple(R.drawable.happy, R.string.cheer, R.string.good)
            R.id.bad -> Triple(R.drawable.sad, R.string.support, R.string.bad)
            else -> Triple(R.drawable.calm, R.string.calm, R.string.neutral)
        }
        face.setImageResource(image)
        face.contentDescription = getString(label)
        message.text = getString(text, user)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putString("user", user)
        outState.putInt("answer", answer)
        super.onSaveInstanceState(outState)
    }
}
