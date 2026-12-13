package kz.saq.app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    private var role = "student"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        role = intent.getStringExtra("role") ?: "student"

        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val tvRegister = findViewById<TextView>(R.id.tvRegister)
        val title = findViewById<TextView>(R.id.tvLoginTitle)
        val description = findViewById<TextView>(R.id.tvLoginDescription)

        val language = getSharedPreferences("SAQ_PREFS", MODE_PRIVATE)
            .getString("language", "kk") ?: "kk"

        when (language) {
            "kk" -> {
                title.text = "Қош келдіңіз!"
                description.text = "Аккаунтыңызға кіріңіз"
                etEmail.hint = "Электрондық пошта"
                etPassword.hint = "Құпиясөз"
                btnLogin.text = "Кіру"
                tvRegister.text = "Аккаунтыңыз жоқ па? Тіркелу"
            }

            "ru" -> {
                title.text = "С возвращением!"
                description.text = "Войдите в свой аккаунт"
                etEmail.hint = "Электронная почта"
                etPassword.hint = "Пароль"
                btnLogin.text = "Войти"
                tvRegister.text = "Нет аккаунта? Регистрация"
            }

            else -> {
                title.text = "Welcome back!"
                description.text = "Sign in to your account"
                etEmail.hint = "Email address"
                etPassword.hint = "Password"
                btnLogin.text = "Login"
                tvRegister.text = "Don't have an account? Register"
            }
        }

        btnLogin.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString()

            if (email.isEmpty() || password.isEmpty()) {
                showMessage(language, "empty")
                return@setOnClickListener
            }

            val prefs = getSharedPreferences("SAQ_PREFS", MODE_PRIVATE)
            val savedEmail = prefs.getString("${role}_email", "")
            val savedPassword = prefs.getString("${role}_password", "")

            if (email == savedEmail && password == savedPassword &&
                !savedEmail.isNullOrEmpty()
            ) {
                val nextActivity = if (role == "parent") {
                    ParentHomeActivity::class.java
                } else {
                    StudentHomeActivity::class.java
                }

                startActivity(Intent(this, nextActivity))
                finish()
            } else {
                showMessage(language, "incorrect")
            }
        }

        tvRegister.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            intent.putExtra("role", role)
            startActivity(intent)
        }
    }

    private fun showMessage(language: String, type: String) {
        val message = when (language) {
            "kk" -> if (type == "empty")
                "Барлық өрісті толтырыңыз"
            else
                "Email немесе құпиясөз қате. Алдымен тіркеліңіз."

            "ru" -> if (type == "empty")
                "Заполните все поля"
            else
                "Неверный email или пароль. Сначала зарегистрируйтесь."

            else -> if (type == "empty")
                "Fill in all fields"
            else
                "Incorrect email or password. Register first."
        }

        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }
}