package ru.et203.task3

import android.app.Activity
import android.os.Bundle
import android.widget.*

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val star = findViewById<ImageView>(R.id.star)
        val button = findViewById<Button>(R.id.click)
        val reset = findViewById<Button>(R.id.reset)
        val starText = findViewById<TextView>(R.id.stars)
        val buttonText = findViewById<TextView>(R.id.clicks)

        var stars = 0
        var clicks = 0
        starText.text = getString(R.string.counter, stars)
        buttonText.text = getString(R.string.button_count, clicks)

        star.setOnClickListener {
            stars++
            starText.text = getString(R.string.counter, stars)
        }

        button.setOnClickListener {
            clicks++
            buttonText.text = getString(R.string.button_count, clicks)
        }

        reset.setOnClickListener {
            stars = 0
            clicks = 0
            starText.text = getString(R.string.counter, stars)
            buttonText.text = getString(R.string.button_count, clicks)
        }
    }
}
