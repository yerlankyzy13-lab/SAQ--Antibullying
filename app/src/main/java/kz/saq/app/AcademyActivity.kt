package kz.saq.app

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class AcademyActivity : AppCompatActivity() {

    private var language = "kk"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_academy)

        language = getSharedPreferences("SAQ_PREFS", MODE_PRIVATE)
            .getString("language", "kk") ?: "kk"

        val title = findViewById<TextView>(R.id.tvAcademyTitle)

        title.text = when (language) {
            "kk" -> "📚 Қауіпсіздік академиясы"
            "ru" -> "📚 Академия безопасности"
            else -> "📚 Safety Academy"
        }

        findViewById<Button>(R.id.lesson1).apply {
            text = when (language) {
                "kk" -> "🔐 Жеке деректерді қорғау"
                "ru" -> "🔐 Защита личных данных"
                else -> "🔐 Protect Personal Data"
            }

            setOnClickListener {
                when (language) {
                    "kk" -> showLesson(
                        "Жеке деректерді қорғау",
                        "Құпиясөздеріңізді, үй мекенжайыңызды, телефон нөміріңізді және жеке ақпаратыңызды интернеттегі бейтаныс адамдарға бермеңіз."
                    )
                    "ru" -> showLesson(
                        "Защита личных данных",
                        "Не сообщайте незнакомцам в интернете свои пароли, домашний адрес, номер телефона и личную информацию."
                    )
                    else -> showLesson(
                        "Protect Personal Data",
                        "Do not share your passwords, home address, phone number or private information with strangers online."
                    )
                }
            }
        }

        findViewById<Button>(R.id.lesson2).apply {
            text = when (language) {
                "kk" -> "🛡️ Кибербуллинг"
                "ru" -> "🛡️ Кибербуллинг"
                else -> "🛡️ Cyberbullying"
            }

            setOnClickListener {
                when (language) {
                    "kk" -> showLesson(
                        "Кибербуллинг",
                        "Жағымсыз хабарламаларға жауап бермеңіз. Дәлелдерді сақтаңыз, пайдаланушыны бұғаттаңыз және сенімді ересек адамға айтыңыз."
                    )
                    "ru" -> showLesson(
                        "Кибербуллинг",
                        "Не отвечайте на оскорбительные сообщения. Сохраните доказательства, заблокируйте пользователя и расскажите взрослому, которому доверяете."
                    )
                    else -> showLesson(
                        "Cyberbullying",
                        "Do not respond to harmful messages. Save evidence, block the person and tell a trusted adult."
                    )
                }
            }
        }

        findViewById<Button>(R.id.lesson3).apply {
            text = when (language) {
                "kk" -> "🔗 Күдікті сілтемелер"
                "ru" -> "🔗 Подозрительные ссылки"
                else -> "🔗 Suspicious Links"
            }

            setOnClickListener {
                when (language) {
                    "kk" -> showLesson(
                        "Күдікті сілтемелер",
                        "Белгісіз сілтемелерді ашпаңыз. Сайт мекенжайын тексеріңіз және күмәнді беттерге жеке ақпаратыңызды енгізбеңіз."
                    )
                    "ru" -> showLesson(
                        "Подозрительные ссылки",
                        "Не открывайте неизвестные ссылки. Проверяйте адрес сайта и не вводите личные данные на подозрительных страницах."
                    )
                    else -> showLesson(
                        "Suspicious Links",
                        "Avoid opening unknown links. Check the website address and never enter personal information on suspicious pages."
                    )
                }
            }
        }

        findViewById<Button>(R.id.lesson4).apply {
            text = when (language) {
                "kk" -> "💜 Сенімді қолдау"
                "ru" -> "💜 Поддержка близких"
                else -> "💜 Trusted Support"
            }

            setOnClickListener {
                when (language) {
                    "kk" -> showLesson(
                        "Сенімді қолдау",
                        "Егер интернеттегі жағдай сізге жайсыздық тудырса, ата-анаңызбен, мұғаліммен немесе сенімді ересек адаммен сөйлесіңіз."
                    )
                    "ru" -> showLesson(
                        "Поддержка близких",
                        "Если что-то в интернете вызывает у вас дискомфорт, поговорите с родителем, учителем или другим взрослым, которому доверяете."
                    )
                    else -> showLesson(
                        "Trusted Support",
                        "If something online makes you uncomfortable, speak with a parent, teacher or another trusted adult."
                    )
                }
            }
        }
    }

    private fun showLesson(title: String, content: String) {
        val buttonText = when (language) {
            "kk" -> "Түсінікті"
            "ru" -> "Понятно"
            else -> "Got it"
        }

        AlertDialog.Builder(this)
            .setTitle(title)
            .setMessage(content)
            .setPositiveButton(buttonText, null)
            .show()
    }
}