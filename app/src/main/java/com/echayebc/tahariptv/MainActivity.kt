package com.echayebc.tahariptv

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val addButton = findViewById<Button>(R.id.btn_add_playlist)
        addButton.setOnClickListener {
            // لا شيء بعد — سيتم ربط الإضافة بقائمة التشغيل لاحقاً
        }
    }
}