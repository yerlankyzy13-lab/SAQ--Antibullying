package kz.saq.app

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AiAssistantActivity : AppCompatActivity() {

    private lateinit var chat: TextView
    private lateinit var message: EditText
    private lateinit var assistantTitle: TextView

    private var language = "kk"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ai_assistant)

        language = getSharedPreferences("SAQ_PREFS", MODE_PRIVATE)
            .getString("language", "kk") ?: "kk"

        chat = findViewById(R.id.tvChat)
        message = findViewById(R.id.etMessage)
        assistantTitle = findViewById(R.id.tvAssistantTitle)

        val send = findViewById<Button>(R.id.btnSend)

        when (language) {
            "kk" -> {
                assistantTitle.text = "SAQ AI көмекшісі 💬"
                chat.text = "SAQ көмекшісі: Сәлем! Сізге қалай көмектесе аламын?"
                message.hint = "Хабарламаңызды жазыңыз..."
                send.text = "Жіберу"
            }

            "ru" -> {
                assistantTitle.text = "SAQ AI помощник 💬"
                chat.text = "SAQ помощник: Здравствуйте! Чем могу помочь?"
                message.hint = "Напишите сообщение..."
                send.text = "Отправить"
            }

            else -> {
                assistantTitle.text = "SAQ AI Assistant 💬"
                chat.text = "SAQ Assistant: Hello! How can I help you?"
                message.hint = "Write your message..."
                send.text = "Send"
            }
        }

        send.setOnClickListener {
            sendMessage()
        }
    }

    private fun sendMessage() {
        val text = message.text.toString().trim()

        if (text.isEmpty()) {
            val warning = when (language) {
                "kk" -> "Алдымен хабарлама жазыңыз"
                "ru" -> "Сначала напишите сообщение"
                else -> "Please enter a message first"
            }

            Toast.makeText(this, warning, Toast.LENGTH_SHORT).show()
            return
        }

        val lowerText = text.lowercase()

        val reply = when {
            lowerText.contains("bully") ||
                    lowerText.contains("cyber") ||
                    lowerText.contains("буллинг") ||
                    lowerText.contains("кибербуллинг") ||
                    lowerText.contains("травля") -> {
                when (language) {
                    "kk" -> "Сіз онлайн ортада қауіпсіз болуға лайықсыз. Қажет болса, сенімді ересек адамға хабарласып, дәлелдерді сақтаңыз."
                    "ru" -> "Вы заслуживаете безопасности в интернете. При необходимости обратитесь к взрослому, которому доверяете, и сохраните подтверждения."
                    else -> "You deserve to feel safe online. If needed, talk to a trusted adult and keep relevant evidence."
                }
            }

            lowerText.contains("help") ||
                    lowerText.contains("көмек") ||
                    lowerText.contains("помощь") -> {
                when (language) {
                    "kk" -> "Мен жалпы қолдау көрсетуге дайынмын. Сонымен қатар сенімді ересек адаммен сөйлесе аласыз."
                    "ru" -> "Я готов предоставить общую поддержку. Вы также можете поговорить со взрослым, которому доверяете."
                    else -> "I'm here to provide general support. You can also talk to a trusted adult."
                }
            }

            lowerText.contains("sad") ||
                    lowerText.contains("мұң") ||
                    lowerText.contains("груст") -> {
                when (language) {
                    "kk" -> "Сіздің сезімдеріңіз маңызды. Сенетін адамыңызбен сөйлесіп көріңіз."
                    "ru" -> "Ваши чувства важны. Попробуйте поговорить с человеком, которому доверяете."
                    else -> "Your feelings matter. Consider talking with someone you trust."
                }
            }

            else -> {
                when (language) {
                    "kk" -> "Хабарламаңызға рақмет. Не болғанын толығырақ айтып бере аласыз ба?"
                    "ru" -> "Спасибо, что поделились. Можете рассказать немного подробнее?"
                    else -> "Thank you for sharing. Can you tell me a little more?"
                }
            }
        }

        val userLabel = when (language) {
            "kk" -> "Сіз"
            "ru" -> "Вы"
            else -> "You"
        }

        val assistantLabel = when (language) {
            "kk" -> "SAQ көмекшісі"
            "ru" -> "SAQ помощник"
            else -> "SAQ Assistant"
        }

        chat.append("\n\n$userLabel: $text\n\n$assistantLabel: $reply")
        message.text.clear()
    }
}