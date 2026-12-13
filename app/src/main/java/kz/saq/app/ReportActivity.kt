package kz.saq.app

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ReportActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_report)

        val title = findViewById<TextView>(R.id.tvReportTitle)
        val spinner = findViewById<Spinner>(R.id.spinnerType)
        val description = findViewById<EditText>(R.id.etDescription)
        val location = findViewById<EditText>(R.id.etLocation)
        val anonymous = findViewById<CheckBox>(R.id.cbAnonymous)
        val submit = findViewById<Button>(R.id.btnSubmitReport)

        val language = getSharedPreferences("SAQ_PREFS", MODE_PRIVATE)
            .getString("language", "kk") ?: "kk"

        val types = when (language) {
            "kk" -> arrayOf(
                "Кибербуллинг",
                "Қудалау",
                "Қорқыту",
                "Кемсітушілік",
                "Біреудің атынан әрекет ету",
                "Басқа"
            )

            "ru" -> arrayOf(
                "Кибербуллинг",
                "Преследование",
                "Угрозы",
                "Дискриминация",
                "Выдача себя за другого",
                "Другое"
            )

            else -> arrayOf(
                "Cyberbullying",
                "Harassment",
                "Threats",
                "Discrimination",
                "Impersonation",
                "Other"
            )
        }

        spinner.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            types
        )

        when (language) {
            "kk" -> {
                title.text = "Оқиға туралы хабарлау"
                description.hint = "Не болғанын сипаттаңыз..."
                location.hint = "Оқиға орны (міндетті емес)"
                anonymous.text = "Анонимді түрде жіберу"
                submit.text = "Шағым жіберу"
            }

            "ru" -> {
                title.text = "Сообщить о происшествии"
                description.hint = "Опишите, что произошло..."
                location.hint = "Место происшествия (необязательно)"
                anonymous.text = "Отправить анонимно"
                submit.text = "Отправить жалобу"
            }

            else -> {
                title.text = "Report an Incident"
                description.hint = "Describe what happened..."
                location.hint = "Location (optional)"
                anonymous.text = "Submit anonymously"
                submit.text = "Submit Report"
            }
        }

        submit.setOnClickListener {
            val text = description.text.toString().trim()

            if (text.length < 5) {
                val message = when (language) {
                    "kk" -> "Оқиғаны кемінде 5 таңбамен сипаттаңыз"
                    "ru" -> "Опишите происшествие минимум 5 символами"
                    else -> "Please describe the incident (at least 5 characters)"
                }

                Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val successMessage = when (language) {
                "kk" -> "Демо шағым сәтті жіберілді!"
                "ru" -> "Демо-жалоба успешно отправлена!"
                else -> "Demo report submitted successfully!"
            }

            Toast.makeText(
                this,
                successMessage,
                Toast.LENGTH_LONG
            ).show()

            description.text.clear()
            location.text.clear()
            anonymous.isChecked = true
        }
    }
}