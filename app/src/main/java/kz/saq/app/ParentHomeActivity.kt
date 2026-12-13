package kz.saq.app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ParentHomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_parent_home)

        val language = getSharedPreferences("SAQ_PREFS", MODE_PRIVATE)
            .getString("language", "kk") ?: "kk"

        val title = findViewById<TextView>(R.id.tvParentTitle)
        val connectChild = findViewById<Button>(R.id.btnConnectChild)
        val safety = findViewById<Button>(R.id.btnSafety)
        val academy = findViewById<Button>(R.id.btnAcademy)
        val notifications = findViewById<Button>(R.id.btnNotifications)
        val ai = findViewById<Button>(R.id.btnAI)

        when (language) {
            "kk" -> {
                title.text = "Ата-ана панелі"
                connectChild.text = "👨‍👩‍👧  Баланы байланыстыру"
                safety.text = "🛡️  Қауіпсіздік ұсыныстары"
                academy.text = "📚  Қауіпсіздік академиясы"
                notifications.text = "🔔  Хабарландырулар"
                ai.text = "🤖  Қолдау көмекшісі"
            }

            "ru" -> {
                title.text = "Панель родителя"
                connectChild.text = "👨‍👩‍👧  Подключить ребёнка"
                safety.text = "🛡️  Рекомендации по безопасности"
                academy.text = "📚  Академия безопасности"
                notifications.text = "🔔  Уведомления"
                ai.text = "🤖  Помощник поддержки"
            }

            else -> {
                title.text = "Parent Dashboard"
                connectChild.text = "👨‍👩‍👧  Connect Child"
                safety.text = "🛡️  Safety Recommendations"
                academy.text = "📚  Safety Academy"
                notifications.text = "🔔  Notifications"
                ai.text = "🤖  Support Assistant"
            }
        }

        connectChild.setOnClickListener {
            openScreen(ConnectChildActivity::class.java)
        }

        safety.setOnClickListener {
            openScreen(ParentSafetyActivity::class.java)
        }

        academy.setOnClickListener {
            openScreen(AcademyActivity::class.java)
        }

        notifications.setOnClickListener {
            openScreen(NotificationsActivity::class.java)
        }

        ai.setOnClickListener {
            openScreen(AiAssistantActivity::class.java)
        }
    }

    private fun openScreen(activity: Class<*>) {
        startActivity(Intent(this, activity))
    }
}