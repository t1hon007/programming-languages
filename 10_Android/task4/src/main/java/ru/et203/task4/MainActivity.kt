package ru.et203.task4

import android.app.Activity
import android.os.Bundle
import android.widget.*

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val text = findViewById<TextView>(R.id.sample)
        val screen = findViewById<ScrollView>(R.id.root_layout)
        val color = findViewById<TextView>(R.id.background)
        var size = 28f

        findViewById<Button>(R.id.plus).setOnClickListener {
            if (size < 72) size += 2
            text.textSize = size
        }

        findViewById<Button>(R.id.minus).setOnClickListener {
            if (size > 12) size -= 2
            text.textSize = size
        }

        findViewById<Button>(R.id.red).setOnClickListener {
            screen.setBackgroundResource(R.color.red)
            color.setText(R.string.red)
        }

        findViewById<Button>(R.id.green).setOnClickListener {
            screen.setBackgroundResource(R.color.green)
            color.setText(R.string.green)
        }

        findViewById<Button>(R.id.blue).setOnClickListener {
            screen.setBackgroundResource(R.color.blue)
            color.setText(R.string.blue)
        }

        findViewById<Button>(R.id.reset).setOnClickListener {
            size = 28f
            text.textSize = size
            screen.setBackgroundResource(R.color.white)
            color.setText(R.string.white)
        }
    }
}
