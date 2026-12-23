package ru.et203.task4

import android.app.Activity
import android.os.Bundle
import android.widget.*

class MainActivity : Activity() {
    private var size = 28
    private var color = R.color.white

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        if (savedInstanceState != null) {
            size = savedInstanceState.getInt("size")
            color = savedInstanceState.getInt("color")
        }
        showSize()
        changeColor(color)

        findViewById<Button>(R.id.minus).setOnClickListener {
            if (size > 12) size -= 2
            showSize()
        }
        findViewById<Button>(R.id.plus).setOnClickListener {
            if (size < 72) size += 2
            showSize()
        }

        findViewById<Button>(R.id.red).setOnClickListener {
            changeColor(R.color.red)
        }
        findViewById<Button>(R.id.green).setOnClickListener {
            changeColor(R.color.green)
        }
        findViewById<Button>(R.id.blue).setOnClickListener {
            changeColor(R.color.blue)
        }
        findViewById<Button>(R.id.reset).setOnClickListener {
            size = 28
            showSize()
            changeColor(R.color.white)
        }
    }

    private fun showSize() {
        val text = findViewById<TextView>(R.id.sample)
        val label = findViewById<TextView>(R.id.size)
        text.textSize = size.toFloat()
        label.text = getString(R.string.size, size)
    }

    private fun changeColor(newColor: Int) {
        color = newColor
        val screen = findViewById<ScrollView>(R.id.root_layout)
        val label = findViewById<TextView>(R.id.background)
        screen.setBackgroundResource(color)
        val name = when (color) {
            R.color.red -> R.string.red
            R.color.green -> R.string.green
            R.color.blue -> R.string.blue
            else -> R.string.white
        }
        label.text = getString(R.string.background, getString(name))
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putInt("size", size)
        outState.putInt("color", color)
        super.onSaveInstanceState(outState)
    }
}
