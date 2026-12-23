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
        stars = savedInstanceState?.getInt("stars") ?: 0
        clicks = savedInstanceState?.getInt("clicks") ?: 0
        val image = findViewById<ImageView>(R.id.star)
        image.setOnClickListener {
            stars++
            image.scaleX = 0.88f
            image.scaleY = 0.88f
            image.animate().scaleX(1f).scaleY(1f).setDuration(160).start()
            refresh()
        }
        findViewById<Button>(R.id.click).setOnClickListener {
            clicks++
            refresh()
        }
        findViewById<Button>(R.id.reset).setOnClickListener {
            stars = 0
            clicks = 0
            refresh()
        }
        refresh()
    }

    private fun refresh() {
        findViewById<TextView>(R.id.stars).text = getString(R.string.counter, stars)
        findViewById<TextView>(R.id.clicks).text = getString(R.string.button_count, clicks)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putInt("stars", stars)
        outState.putInt("clicks", clicks)
        super.onSaveInstanceState(outState)
    }
}
