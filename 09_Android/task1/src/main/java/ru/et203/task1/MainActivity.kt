package ru.et203.task1

import android.app.Activity
import android.os.Bundle
import android.widget.*
import android.content.Intent

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val photo = findViewById<ImageView>(R.id.photo)
        val button = findViewById<Button>(R.id.select)

        // При запуске картинка опускается сверху.
        photo.translationY = -300f
        photo.animate().translationY(0f).setDuration(800)

        button.setOnClickListener {
            val gallery = Intent(Intent.ACTION_GET_CONTENT)
            gallery.type = "image/*"
            startActivityForResult(gallery, 1)
        }
    }

    // Показываем выбранное фото.
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode == RESULT_OK && data != null) {
            val photo = findViewById<ImageView>(R.id.photo)
            photo.setImageURI(data.data)
            photo.alpha = 0f
            photo.animate().alpha(1f).setDuration(800)
        }
    }
}
