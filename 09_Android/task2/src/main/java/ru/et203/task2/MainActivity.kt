package ru.et203.task2

import android.app.Activity
import android.os.Bundle
import android.widget.*

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val name = findViewById<EditText>(R.id.name)
        val mood = findViewById<RadioGroup>(R.id.mood)
        val button = findViewById<Button>(R.id.reply)
        val face = findViewById<ImageView>(R.id.face)
        val text = findViewById<TextView>(R.id.message)

        button.setOnClickListener {
            val user = name.text.toString().trim()

            if (user.isEmpty()) {
                name.error = getString(R.string.missing_name)
            } else if (mood.checkedRadioButtonId == R.id.good) {
                face.setImageResource(R.drawable.happy)
                text.text = getString(R.string.cheer, user)
            } else if (mood.checkedRadioButtonId == R.id.neutral) {
                face.setImageResource(R.drawable.calm)
                text.text = getString(R.string.calm, user)
            } else if (mood.checkedRadioButtonId == R.id.bad) {
                face.setImageResource(R.drawable.sad)
                text.text = getString(R.string.support, user)
            } else {
                text.setText(R.string.missing_mood)
            }
        }
    }

    // После поворота Android восстанавливает имя и выбранную кнопку.
    override fun onRestoreInstanceState(state: Bundle) {
        super.onRestoreInstanceState(state)
        val name = findViewById<EditText>(R.id.name)
        val mood = findViewById<RadioGroup>(R.id.mood)
        if (name.text.isNotBlank() && mood.checkedRadioButtonId != -1) {
            findViewById<Button>(R.id.reply).performClick()
        }
    }
}
