package kz.saq.app

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SafeTypeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_safe_type)

        val title = findViewById<TextView>(R.id.tvSafeTypeTitle)
        val description = findViewById<TextView>(R.id.tvSafeTypeDescription)
        val input = findViewById<EditText>(R.id.etSafeText)
        val check = findViewById<Button>(R.id.btnCheck)
        val result = findViewById<TextView>(R.id.tvResult)

        val language = getSharedPreferences("SAQ_PREFS", MODE_PRIVATE)
            .getString("language", "kk") ?: "kk"

        when (language) {
            "kk" -> {
                title.text = "🛡️ SafeType"
                description.text = "Хабарламаны жібермес бұрын жағымсыз сөздердің бар-жоғын тексеріңіз."
                input.hint = "Хабарламаңызды осында жазыңыз..."
                check.text = "Мәтінді тексеру"
                result.text = "Мәтінді тексеру үшін хабарлама енгізіңіз."
            }

            "ru" -> {
                title.text = "🛡️ SafeType"
                description.text = "Проверьте сообщение на наличие оскорбительных слов перед отправкой."
                input.hint = "Напишите сообщение здесь..."
                check.text = "Проверить текст"
                result.text = "Введите сообщение для проверки."
            }

            else -> {
                title.text = "🛡️ SafeType"
                description.text = "Check your message for potentially harmful words before sending."
                input.hint = "Write your message here..."
                check.text = "Check text"
                result.text = "Enter a message to check."
            }
        }

        check.setOnClickListener {
            val text = input.text.toString().trim()

            if (text.isEmpty()) {
                result.text = when (language) {
                    "kk" -> "Алдымен хабарлама енгізіңіз."
                    "ru" -> "Сначала введите сообщение."
                    else -> "Please enter a message first."
                }
                return@setOnClickListener
            }

            val riskyWords = listOf(
                "stupid", "idiot", "hate",
                "ақымақ", "жек көремін",
                "дурак", "ненавижу", "тупой",
                "травля", "оскорбление"
            )

            val found = riskyWords.any {
                text.contains(it, ignoreCase = true)
            }

            val message = if (found) {
                when (language) {
                    "kk" -> "⚠️ Мәтінде жағымсыз сөздер болуы мүмкін. Хабарламаны жібермес бұрын қайта қарап шығыңыз."
                    "ru" -> "⚠️ В тексте могут присутствовать оскорбительные слова. Пересмотрите сообщение перед отправкой."
                    else -> "⚠️ Potentially harmful language detected. Review your message before sending."
                }
            } else {
                when (language) {
                    "kk" -> "✅ Айқын жағымсыз сөздер анықталмады. Әрқашан бір-біріңізбен құрметпен сөйлесіңіз."
                    "ru" -> "✅ Очевидных оскорбительных слов не обнаружено. Всегда общайтесь уважительно."
                    else -> "✅ No obvious harmful words detected. Always communicate respectfully."
                }
            }

            val demoNote = when (language) {
                "kk" -> "\n\nДемо тексеру: сөздер тізімі арқылы жұмыс істейді. Бұл толық AI жүйесі емес."
                "ru" -> "\n\nДемо-проверка: работает на основе списка слов. Это не полноценная AI-система."
                else -> "\n\nDemo word-based check — not a full AI moderation system."
            }

            result.text = message + demoNote
        }
    }
}