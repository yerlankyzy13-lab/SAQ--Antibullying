package kz.saq.app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class RoleActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_role)

        val title = findViewById<TextView>(R.id.tvRoleTitle)
        val description = findViewById<TextView>(R.id.tvRoleDescription)
        val student = findViewById<Button>(R.id.btnStudent)
        val parent = findViewById<Button>(R.id.btnParent)

        val language = getSharedPreferences("SAQ_PREFS", MODE_PRIVATE)
            .getString("language", "kk") ?: "kk"

        when (language) {
            "kk" -> {
                title.text = "Сіз кімсіз?"
                description.text = "Жалғастыру үшін рөліңізді таңдаңыз"
                student.text = "🎓  Оқушы"
                parent.text = "👨‍👩‍👧  Ата-ана"
            }
            "ru" -> {
                title.text = "Кто вы?"
                description.text = "Выберите свою роль"
                student.text = "🎓  Ученик"
                parent.text = "👨‍👩‍👧  Родитель"
            }
            else -> {
                title.text = "Who are you?"
                description.text = "Choose your role to continue"
                student.text = "🎓  Student"
                parent.text = "👨‍👩‍👧  Parent"
            }
        }

        student.setOnClickListener { openLogin("student") }
        parent.setOnClickListener { openLogin("parent") }
    }

    private fun openLogin(role: String) {
        val intent = Intent(this, LoginActivity::class.java)
        intent.putExtra("role", role)
        startActivity(intent)
    }
}