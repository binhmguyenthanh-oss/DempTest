package com.example.demptest

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_profile)

        // Giữ nguyên đoạn xử lý tràn viền hệ thống (Edge-to-Edge) của bạn
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnEditProfile = findViewById<Button>(R.id.btnEditProfile)


        btnEditProfile.setOnClickListener {
            Toast.makeText(this, "Tính năng chỉnh sửa đang được cập nhật! ✨", Toast.LENGTH_SHORT).show()
        }
    }
}