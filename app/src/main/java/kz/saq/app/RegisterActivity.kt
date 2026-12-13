package kz.saq.app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val role = intent.getStringExtra("role") ?: "student"

        val etName = findViewById<EditText>(R.id.etName)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnRegister = findViewById<Button>(R.id.btnRegister)

        val title = findViewById<TextView>(R.id.tvRegisterTitle)
        val description = findViewById<TextView>(R.id.tvRegisterDescription)

        val language = getSharedPreferences("SAQ_PREFS", MODE_PRIVATE)
            .getString("language", "kk") ?: "kk"

        when (language) {
            "kk" -> {
                title.text = "Тіркелу"
                description.text = "SAQ қауіпсіз қауымдастығына қосылыңыз"
                etName.hint = "Толық аты-жөніңіз"
                etEmail.hint = "Электрондық пошта"
                etPassword.hint = "Құпиясөз"
                btnRegister.text = "Тіркелу"
            }

            "ru" -> {
                title.text = "Регистрация"
                description.text = "Присоединяйтесь к безопасному сообществу SAQ"
                etName.hint = "Полное имя"
                etEmail.hint = "Электронная почта"
                etPassword.hint = "Пароль"
                btnRegister.text = "Зарегистрироваться"
            }

            else -> {
                title.text = "Create Account"
                description.text = "Join the SAQ safe community"
                etName.hint = "Full name"
                etEmail.hint = "Email address"
                etPassword.hint = "Password"
                btnRegister.text = "Create account"
            }
        }

        btnRegister.setOnClickListener {
            val name = etName.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString()

            if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
                showMessage(language, "empty")
                return@setOnClickListener
            }

            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                showMessage(language, "email")
                return@setOnClickListener
            }

            if (password.length < 6) {
                showMessage(language, "password")
                return@setOnClickListener
            }

            getSharedPreferences("SAQ_PREFS", MODE_PRIVATE)
                .edit()
                .putString("${role}_name", name)
                .putString("${role}_email", email)
                .putString("${role}_password", password)
                .apply()

            showMessage(language, "success")

            val nextActivity = if (role == "parent") {
                ParentHomeActivity::class.java
            } else {
                StudentHomeActivity::class.java
            }

            startActivity(Intent(this, nextActivity))
            finish()
        }
    }

    private fun showMessage(language: String, type: String) {
        val message = when (language) {
            "kk" -> when (type) {
                "empty" -> "Барлық өрісті толтырыңыз"
                "email" -> "Дұрыс email енгізіңіз"
                "password" -> "Құпиясөз кемінде 6 таңбадан тұруы керек"
                else -> "Тіркелу сәтті аяқталды!"
            }

            "ru" -> when (type) {
                "empty" -> "Заполните все поля"
                "email" -> "Введите правильный email"
                "password" -> "Пароль должен содержать минимум 6 символов"
                else -> "Регистрация успешно завершена!"
            }

            else -> when (type) {
                "empty" -> "Fill in all fields"
                "email" -> "Enter a valid email"
                "password" -> "Password must be at least 6 characters"
                else -> "Registration successful!"
            }
        }

        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}