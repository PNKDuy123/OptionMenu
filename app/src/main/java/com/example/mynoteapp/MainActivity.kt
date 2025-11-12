package com.example.mynoteapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.mynoteapp.activities.HomeActivity
import com.example.mynoteapp.activities.LoginActivity
import com.example.mynoteapp.utils.PrefsHelper

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Kiểm tra trạng thái đăng nhập
        val username = PrefsHelper.getUsername(this)
        if (username.isNullOrEmpty()) {
            // Nếu chưa đăng nhập → vào LoginActivity
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        } else {
            // Nếu đã đăng nhập → vào HomeActivity
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
        }

        // Đóng MainActivity để tránh quay lại
        finish()
    }
}
