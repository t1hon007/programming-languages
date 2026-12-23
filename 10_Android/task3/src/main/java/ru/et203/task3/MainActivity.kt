package ru.et203.task3

import android.app.Activity
import android.os.Bundle
import android.widget.*

class MainActivity : Activity() {
    private var stars = 0
    private var clicks = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val star = findViewById<ImageView>(R.id.star)
        val button = findViewById<Button>(R.id.click)
        val reset = findViewById<Button>(R.id.reset)

        if (savedInstanceState != null) {
            stars = savedInstanceState.getInt("stars")
            clicks = savedInstanceState.getInt("clicks")
        }
        showCounts()

        star.setOnClickListener {
            stars++
            showCounts()
        }

        button.setOnClickListener {
            clicks++
            showCounts()
        }

        reset.setOnClickListener {
            stars = 0
            clicks = 0
            showCounts()
        }
    }

    private fun showCounts() {
        val starText = findViewById<TextView>(R.id.stars)
        val buttonText = findViewById<TextView>(R.id.clicks)
        starText.text = getString(R.string.counter, stars)
        buttonText.text = getString(R.string.button_count, clicks)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putInt("stars", stars)
        outState.putInt("clicks", clicks)
        super.onSaveInstanceState(outState)
    }
}
