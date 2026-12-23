package ru.et203.task2

import android.app.Activity
import android.os.Bundle
import android.widget.*

class MainActivity : Activity() {
    private var name = ""
    private var mood = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val input = findViewById<EditText>(R.id.name)
        val options = findViewById<RadioGroup>(R.id.mood)
        val button = findViewById<Button>(R.id.reply)

        if (savedInstanceState != null) {
            name = savedInstanceState.getString("name", "")
            mood = savedInstanceState.getInt("mood")
            showAnswer()
        }

        button.setOnClickListener {
            if (input.text.isBlank()) {
                input.error = getString(R.string.missing_name)
            } else if (options.checkedRadioButtonId == -1) {
                Toast.makeText(this, R.string.missing_mood, Toast.LENGTH_SHORT).show()
            } else {
                name = input.text.toString().trim()
                mood = options.checkedRadioButtonId
                showAnswer()
            }
        }
    }

    private fun showAnswer() {
        val face = findViewById<ImageView>(R.id.face)
        val text = findViewById<TextView>(R.id.message)

        when (mood) {
            R.id.good -> {
                face.setImageResource(R.drawable.happy)
                text.text = getString(R.string.cheer, name)
            }
            R.id.neutral -> {
                face.setImageResource(R.drawable.calm)
                text.text = getString(R.string.calm, name)
            }
            R.id.bad -> {
                face.setImageResource(R.drawable.sad)
                text.text = getString(R.string.support, name)
            }
        }
    }

    // Запоминаем ответ при повороте экрана.
    override fun onSaveInstanceState(outState: Bundle) {
        outState.putString("name", name)
        outState.putInt("mood", mood)
        super.onSaveInstanceState(outState)
    }
}
