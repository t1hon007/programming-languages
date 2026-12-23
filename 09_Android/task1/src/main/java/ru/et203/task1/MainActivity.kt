package ru.et203.task1

import android.app.Activity
import android.os.Bundle
import android.widget.*
import android.content.Intent
import android.net.Uri
import android.view.animation.OvershootInterpolator

class MainActivity : Activity() {
    private lateinit var photo: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        photo = findViewById(R.id.photo)
        getPreferences(MODE_PRIVATE).getString("photo", null)?.let {
            showPhoto(Uri.parse(it))
        }
        animatePhoto()
        photo.setOnClickListener { animatePhoto() }
        findViewById<Button>(R.id.select).setOnClickListener {
            val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
                addCategory(Intent.CATEGORY_OPENABLE)
                type = "image/*"
            }
            startActivityForResult(intent, 1)
        }
    }

    private fun animatePhoto() {
        photo.translationY = -180f * resources.displayMetrics.density
        photo.alpha = 0f
        photo.animate().translationY(0f).alpha(1f).setDuration(850)
            .setInterpolator(OvershootInterpolator(1.3f)).start()
    }

    private fun showPhoto(uri: Uri) {
        try {
            photo.setImageURI(uri)
        } catch (_: SecurityException) {
            photo.setImageDrawable(null)
        }
        if (photo.drawable == null) {
            photo.setImageResource(R.drawable.profile)
            Toast.makeText(this, R.string.error, Toast.LENGTH_SHORT).show()
        }
    }

    @Deprecated("Системный обработчик результата выбора файла")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode != 1 || resultCode != RESULT_OK) return
        val uri = data?.data ?: return
        try {
            contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION)
            getPreferences(MODE_PRIVATE).edit().putString("photo", uri.toString()).apply()
        } catch (_: SecurityException) {
            // Некоторые поставщики дают доступ только до закрытия приложения.
        }
        showPhoto(uri)
        animatePhoto()
    }
}
