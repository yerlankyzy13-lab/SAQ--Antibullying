package kz.saq.app

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class NotificationsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_notifications)

        val language = getSharedPreferences("SAQ_PREFS", MODE_PRIVATE)
            .getString("language", "kk") ?: "kk"

        val title = findViewById<TextView>(R.id.tvNotificationsTitle)

        when (language) {
            "kk" -> {
                title.text = "🔔 Хабарландырулар"
            }

            "ru" -> {
                title.text = "🔔 Уведомления"
            }

            else -> {
                title.text = "🔔 Notifications"
            }
        }
    }
}