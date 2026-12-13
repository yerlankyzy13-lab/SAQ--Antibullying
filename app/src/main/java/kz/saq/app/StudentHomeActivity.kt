package kz.saq.app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class StudentHomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student_home)

        val prefs = getSharedPreferences("SAQ_PREFS", MODE_PRIVATE)
        val name = prefs.getString("student_name", "Student") ?: "Student"
        val language = prefs.getString("language", "kk") ?: "kk"

        val welcome = findViewById<TextView>(R.id.tvWelcome)
        val description = findViewById<TextView>(R.id.tvHomeDescription)

        val report = findViewById<Button>(R.id.btnReport)
        val ai = findViewById<Button>(R.id.btnAI)
        val safeType = findViewById<Button>(R.id.btnSafeType)
        val academy = findViewById<Button>(R.id.btnAcademy)
        val mood = findViewById<Button>(R.id.btnMood)

        when (language) {
            "kk" -> {
                welcome.text = "Қош келдіңіз, $name!"
                description.text = "Бүгін сізге қалай көмектесе аламыз?"
                report.text = "📝  Шағым жіберу"
                ai.text = "🤖  AI көмекшісі"
                safeType.text = "🛡️  SafeType қауіпсіз пернетақтасы"
                academy.text = "📚  Қауіпсіздік академиясы"
                mood.text = "💜  Көңіл күйім"
            }

            "ru" -> {
                welcome.text = "Добро пожаловать, $name!"
                description.text = "Чем мы можем помочь вам сегодня?"
                report.text = "📝  Отправить жалобу"
                ai.text = "🤖  AI-помощник"
                safeType.text = "🛡️  Безопасная клавиатура SafeType"
                academy.text = "📚  Академия безопасности"
                mood.text = "💜  Моё настроение"
            }

            else -> {
                welcome.text = "Welcome, $name!"
                description.text = "How can we help you today?"
                report.text = "📝  Submit a report"
                ai.text = "🤖  AI Assistant"
                safeType.text = "🛡️  SafeType Keyboard"
                academy.text = "📚  Safety Academy"
                mood.text = "💜  My Mood"
            }
        }

        report.setOnClickListener {
            openScreen(ReportActivity::class.java)
        }

        ai.setOnClickListener {
            openScreen(AiAssistantActivity::class.java)
        }

        safeType.setOnClickListener {
            openScreen(SafeTypeActivity::class.java)
        }

        academy.setOnClickListener {
            openScreen(AcademyActivity::class.java)
        }

        mood.setOnClickListener {
            openScreen(MoodActivity::class.java)
        }
    }

    private fun openScreen(activity: Class<*>) {
        startActivity(Intent(this, activity))
    }
}