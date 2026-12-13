package kz.saq.app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class OnboardingActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboarding)

        val title = findViewById<TextView>(R.id.tvWelcomeTitle)
        val description = findViewById<TextView>(R.id.tvWelcomeDescription)
        val btnContinue = findViewById<Button>(R.id.btnContinue)

        val language = getSharedPreferences("SAQ_PREFS", MODE_PRIVATE)
            .getString("language", "kk") ?: "kk"

        when (language) {
            "kk" -> {
                title.text = "SAQ-қа қош келдіңіз!"
                description.text =
                    "Цифрлық әлемдегі қауіпсіз кеңістігіңіз. Кибербуллингтен қорғанып, қажет кезде қолдау алыңыз."
                btnContinue.text = "Жалғастыру"
            }

            "ru" -> {
                title.text = "Добро пожаловать в SAQ!"
                description.text =
                    "Ваше безопасное пространство в цифровом мире. Защищайтесь от кибербуллинга и получайте поддержку."
                btnContinue.text = "Продолжить"
            }

            else -> {
                title.text = "Welcome to SAQ!"
                description.text =
                    "Your safe space in the digital world. Protect yourself from cyberbullying and get support whenever you need it."
                btnContinue.text = "Continue"
            }
        }

        btnContinue.setOnClickListener {
            startActivity(Intent(this, RoleActivity::class.java))
        }
    }
}