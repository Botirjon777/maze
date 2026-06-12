package com.example.maze

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class WinActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_win)

        val btn1 = findViewById<Button>(R.id.btnRestart)
        val btn2 = findViewById<Button>(R.id.btnMenu)

        btn1.setOnClickListener {
            val i = Intent(this, GameActivity::class.java)
            startActivity(i)
            finish()
        }
        btn2.setOnClickListener {
            val i = Intent(this, MainActivity::class.java)
            i.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(i)
            finish()
        }
    }
}
