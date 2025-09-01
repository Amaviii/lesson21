package com.example.lesson21

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Создаём список из 100 строк
        val items = (1..100).map { "Элемент $it" }

        // Находим ListView
        val listView = findViewById<ListView>(R.id.listView)

        // Создаём адаптер
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, items)

        // Устанавливаем адаптер
        listView.adapter = adapter

    }
}