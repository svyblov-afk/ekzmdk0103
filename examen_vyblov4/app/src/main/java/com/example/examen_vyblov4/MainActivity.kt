package com.example.invisiblebutton

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.Switch
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var switchShowButton: Switch
    private lateinit var btnInvisible: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        switchShowButton = findViewById(R.id.switchShowButton)
        btnInvisible = findViewById(R.id.btnInvisible)

        // Обработка переключателя
        switchShowButton.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                // Показываем кнопку
                btnInvisible.visibility = View.VISIBLE
            } else {
                // Скрываем кнопку
                btnInvisible.visibility = View.GONE
            }
        }

        // Обработка нажатия на кнопку
        btnInvisible.setOnClickListener {
            Toast.makeText(this, "Кнопка нажата", Toast.LENGTH_SHORT).show()
        }
    }
}