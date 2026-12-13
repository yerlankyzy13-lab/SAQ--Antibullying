package kz.saq.app

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ConnectChildActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_connect_child)

        val title = findViewById<TextView>(R.id.tvConnectTitle)
        val description = findViewById<TextView>(R.id.tvConnectDescription)
        val childName = findViewById<EditText>(R.id.etChildName)
        val connectCode = findViewById<EditText>(R.id.etConnectCode)
        val connect = findViewById<Button>(R.id.btnConnect)

        val language = getSharedPreferences("SAQ_PREFS", MODE_PRIVATE)
            .getString("language", "kk") ?: "kk"

        when (language) {
            "kk" -> {
                title.text = "👨‍👩‍👧 Баланы байланыстыру"
                description.text = "Балаңыздың профилін байланыстыру үшін мәліметтерді енгізіңіз."
                childName.hint = "Баланың аты-жөні"
                connectCode.hint = "Байланыстыру коды"
                connect.text = "Байланыстыру"
            }

            "ru" -> {
                title.text = "👨‍👩‍👧 Подключение ребёнка"
                description.text = "Введите данные для подключения профиля ребёнка."
                childName.hint = "Имя ребёнка"
                connectCode.hint = "Код подключения"
                connect.text = "Подключить"
            }

            else -> {
                title.text = "👨‍👩‍👧 Connect Child"
                description.text = "Enter the details to connect your child's profile."
                childName.hint = "Child's full name"
                connectCode.hint = "Connection code"
                connect.text = "Connect"
            }
        }

        connect.setOnClickListener {
            val name = childName.text.toString().trim()
            val code = connectCode.text.toString().trim()

            if (name.isEmpty() || code.isEmpty()) {
                val warning = when (language) {
                    "kk" -> "Барлық өрісті толтырыңыз."
                    "ru" -> "Пожалуйста, заполните все поля."
                    else -> "Please fill in all fields."
                }

                Toast.makeText(this, warning, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val message = when (language) {
                "kk" -> "Демо режим: баланы байланыстыру үшін қауіпсіз сервер қажет."
                "ru" -> "Демо-режим: для подключения ребёнка необходим защищённый сервер."
                else -> "Demo only: child linking requires a secure server."
            }

            Toast.makeText(this, message, Toast.LENGTH_LONG).show()
        }
    }
}