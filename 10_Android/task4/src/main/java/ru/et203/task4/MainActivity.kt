package ru.et203.task4

import android.app.Activity
import android.os.Bundle
import android.widget.*
import android.util.TypedValue

class MainActivity : Activity() {
    private var size = 28
    private var color = R.color.white
    private var label = R.string.white

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        if (savedInstanceState != null) {
            size = savedInstanceState.getInt("size")
            color = savedInstanceState.getInt("color")
            label = savedInstanceState.getInt("label")
        }
        findViewById<Button>(R.id.minus).setOnClickListener { resize(size - 2) }
        findViewById<Button>(R.id.plus).setOnClickListener { resize(size + 2) }
        findViewById<Button>(R.id.reset).setOnClickListener {
            resize(28)
            paint(R.color.white, R.string.white)
        }
        findViewById<Button>(R.id.red).setOnClickListener { paint(R.color.red, R.string.red) }
        findViewById<Button>(R.id.green).setOnClickListener { paint(R.color.green, R.string.green) }
        findViewById<Button>(R.id.blue).setOnClickListener { paint(R.color.blue, R.string.blue) }
        resize(size)
        paint(color, label)
    }

    private fun resize(value: Int) {
        size = value.coerceIn(12, 72)
        findViewById<TextView>(R.id.sample).setTextSize(TypedValue.COMPLEX_UNIT_SP, size.toFloat())
        findViewById<TextView>(R.id.size).text = getString(R.string.size, size)
        findViewById<Button>(R.id.minus).isEnabled = size > 12
        findViewById<Button>(R.id.plus).isEnabled = size < 72
    }

    private fun paint(value: Int, name: Int) {
        color = value
        label = name
        findViewById<ScrollView>(R.id.root_layout).setBackgroundResource(color)
        findViewById<TextView>(R.id.background).text = getString(R.string.background, getString(label))
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putInt("size", size)
        outState.putInt("color", color)
        outState.putInt("label", label)
        super.onSaveInstanceState(outState)
    }
}
