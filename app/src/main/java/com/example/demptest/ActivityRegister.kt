package com.example.demptest

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val btnRegister = findViewById<Button>(R.id.btnRegister)
        val tvGoToLogin = findViewById<TextView>(R.id.tvGoToLogin)

        // Xử lý nút Đăng ký
        btnRegister.setOnClickListener {
            Toast.makeText(this, "Tạo tài khoản thành công! 🌙", Toast.LENGTH_SHORT).show()
        }

        // Quay lại màn hình Đăng nhập
        tvGoToLogin.setOnClickListener {
            // Lệnh finish() sẽ đóng màn hình Đăng ký hiện tại và tự động quay về màn hình Đăng nhập trước đó
            finish()
        }
    }
}