package kz.saq.app

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ParentSafetyActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_parent_safety)

        val language = getSharedPreferences("SAQ_PREFS", MODE_PRIVATE)
            .getString("language", "kk") ?: "kk"

        val title = findViewById<TextView>(R.id.tvSafetyTitle)
        val description = findViewById<TextView>(R.id.tvSafetyDescription)

        when (language) {
            "kk" -> {
                title.text = "🛡️ Қауіпсіздік ұсыныстары"

                description.text = """
                    Балаңыздың интернеттегі қауіпсіздігін қолдау бойынша кеңестер:

                    1. Ашық сөйлесіңіз
                    Балаңызбен интернетте кездесетін жағдайлар туралы үнемі сөйлесіп отырыңыз.

                    2. Жеке ақпаратты қорғаңыз
                    Құпиясөздер мен жеке деректерді бөгде адамдарға бермеуді үйретіңіз.

                    3. Кибербуллинг белгілеріне назар аударыңыз
                    Баланың көңіл күйі мен онлайн қарым-қатынасына мән беріңіз.

                    4. Сенімді қолдау көрсетіңіз
                    Балаңыз қиындыққа тап болса, оны тыңдап, бірге шешім іздеңіз.

                    5. Қауіпсіздік ережелерін үйретіңіз
                    Күдікті сілтемелерді ашпау және бейтаныс адамдармен жеке ақпарат бөліспеу керектігін түсіндіріңіз.
                """.trimIndent()
            }

            "ru" -> {
                title.text = "🛡️ Рекомендации по безопасности"

                description.text = """
                    Советы по обеспечению безопасности ребёнка в интернете:

                    1. Открыто общайтесь
                    Регулярно обсуждайте с ребёнком ситуации, с которыми он сталкивается в интернете.

                    2. Защищайте личные данные
                    Объясните, почему нельзя передавать пароли и личную информацию посторонним.

                    3. Обращайте внимание на признаки кибербуллинга
                    Следите за настроением ребёнка и его общением в интернете.

                    4. Оказывайте поддержку
                    Если ребёнок столкнулся с трудностями, выслушайте его и вместе найдите решение.

                    5. Объясняйте правила безопасности
                    Научите не открывать подозрительные ссылки и не делиться личными данными с незнакомцами.
                """.trimIndent()
            }

            else -> {
                title.text = "🛡️ Safety Recommendations"

                description.text = """
                    Tips for supporting your child's online safety:

                    1. Communicate openly
                    Regularly talk with your child about their online experiences.

                    2. Protect personal information
                    Teach your child not to share passwords or private information with strangers.

                    3. Notice signs of cyberbullying
                    Pay attention to your child's mood and online interactions.

                    4. Provide trusted support
                    If your child faces difficulties, listen and find a solution together.

                    5. Teach online safety rules
                    Explain why suspicious links should be avoided and personal information should not be shared with strangers.
                """.trimIndent()
            }
        }
    }
}