package kz.saq.app

import android.os.Bundle
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MoodActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_mood)

        val title = findViewById<TextView>(R.id.tvMoodTitle)
        val group = findViewById<RadioGroup>(R.id.rgMood)
        val save = findViewById<Button>(R.id.btnSaveMood)

        val happy = findViewById<RadioButton>(R.id.moodHappy)
        val normal = findViewById<RadioButton>(R.id.moodNormal)
        val sad = findViewById<RadioButton>(R.id.moodSad)
        val angry = findViewById<RadioButton>(R.id.moodAngry)
        val anxious = findViewById<RadioButton>(R.id.moodAnxious)

        val language = getSharedPreferences("SAQ_PREFS", MODE_PRIVATE)
            .getString("language", "kk") ?: "kk"

        when (language) {
            "kk" -> {
                title.text = "💜 Көңіл күйіңіз"
                happy.text = "😊 Жақсы"
                normal.text = "🙂 Қалыпты"
                sad.text = "😔 Көңілсіз"
                angry.text = "😠 Ашулы"
                anxious.text = "😟 Мазасыз"
                save.text = "Сақтау"
            }

            "ru" -> {
                title.text = "💜 Ваше настроение"
                happy.text = "😊 Хорошее"
                normal.text = "🙂 Нормальное"
                sad.text = "😔 Грустное"
                angry.text = "😠 Злое"
                anxious.text = "😟 Тревожное"
                save.text = "Сохранить"
            }

            else -> {
                title.text = "💜 Your mood"
                happy.text = "😊 Happy"
                normal.text = "🙂 Normal"
                sad.text = "😔 Sad"
                angry.text = "😠 Angry"
                anxious.text = "😟 Anxious"
                save.text = "Save"
            }
        }

        save.setOnClickListener {
            val selectedId = group.checkedRadioButtonId

            if (selectedId == -1) {
                val warning = when (language) {
                    "kk" -> "Алдымен көңіл күйіңізді таңдаңыз"
                    "ru" -> "Сначала выберите своё настроение"
                    else -> "Please select your mood"
                }

                Toast.makeText(this, warning, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val selectedMood = findViewById<RadioButton>(selectedId)
            val mood = selectedMood.text.toString()

            getSharedPreferences("SAQ_PREFS", MODE_PRIVATE)
                .edit()
                .putString("last_mood", mood)
                .apply()

            val success = when (language) {
                "kk" -> "Көңіл күйіңіз сақталды 💜"
                "ru" -> "Ваше настроение сохранено 💜"
                else -> "Your mood has been saved 💜"
            }

            Toast.makeText(this, success, Toast.LENGTH_SHORT).show()
        }
    }
}