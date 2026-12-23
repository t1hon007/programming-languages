package ru.et203.task1

import android.app.Activity
import android.os.Bundle
import android.widget.*
import android.content.Intent
import android.net.Uri

class MainActivity : Activity() {
    private lateinit var photo: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        photo = findViewById(R.id.photo)
        val button = findViewById<Button>(R.id.select)

        // Показываем фотографию, которую выбрали в прошлый раз.
        val path = getPreferences(MODE_PRIVATE).getString("photo", "")
        if (!path.isNullOrEmpty()) {
            showPhoto(Uri.parse(path))
        }
        animatePhoto()

        photo.setOnClickListener {
            animatePhoto()
        }
        button.setOnClickListener {
            val intent = Intent(Intent.ACTION_OPEN_DOCUMENT)
            intent.type = "image/*"
            startActivityForResult(intent, 1)
        }
    }

    private fun animatePhoto() {
        photo.translationY = -300f
        photo.animate().translationY(0f).setDuration(800).start()
    }

    private fun showPhoto(uri: Uri) {
        photo.setImageURI(uri)
        if (photo.drawable == null) {
            photo.setImageResource(R.drawable.profile)
            Toast.makeText(this, R.string.error, Toast.LENGTH_SHORT).show()
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode != 1 || resultCode != RESULT_OK) return

        val uri = data?.data ?: return
        showPhoto(uri)
        animatePhoto()

        // Просим Android сохранить доступ к фото после перезапуска.
        try {
            contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION)
            val settings = getPreferences(MODE_PRIVATE)
            settings.edit().putString("photo", uri.toString()).apply()
        } catch (e: SecurityException) {
            // Файл доступен только на время этого запуска.
        }
    }
}
