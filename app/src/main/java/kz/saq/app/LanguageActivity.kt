package kz.saq.app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class LanguageActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_language)

        val btnKazakh = findViewById<Button>(R.id.btnKazakh)
        val btnRussian = findViewById<Button>(R.id.btnRussian)
        val btnEnglish = findViewById<Button>(R.id.btnEnglish)

        btnKazakh.setOnClickListener { selectLanguage("kk") }
        btnRussian.setOnClickListener { selectLanguage("ru") }
        btnEnglish.setOnClickListener { selectLanguage("en") }
    }

    private fun selectLanguage(language: String) {
        getSharedPreferences("SAQ_PREFS", MODE_PRIVATE)
            .edit()
            .putString("language", language)
            .apply()

        startActivity(Intent(this, OnboardingActivity::class.java))
        finish()
    }
}