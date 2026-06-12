package com.example.maze

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class GameActivity : AppCompatActivity() {

    private var playerRow = 0
    private var playerCol = 0

    private lateinit var tvRoom: TextView
    private lateinit var btnUp: Button
    private lateinit var btnDown: Button
    private lateinit var btnLeft: Button
    private lateinit var btnRight: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_game)

        tvRoom   = findViewById(R.id.tvRoom)
        btnUp    = findViewById(R.id.btnUp)
        btnDown  = findViewById(R.id.btnDown)
        btnLeft  = findViewById(R.id.btnLeft)
        btnRight = findViewById(R.id.btnRight)

        val (startRow, startCol) = MazeData.findStart()
        playerRow = startRow
        playerCol = startCol

        updateUI()

        btnUp.setOnClickListener    { move(-1,  0) }
        btnDown.setOnClickListener  { move( 1,  0) }
        btnLeft.setOnClickListener  { move( 0, -1) }
        btnRight.setOnClickListener { move( 0,  1) }
    }

    private fun move(dRow: Int, dCol: Int) {
        playerRow += dRow
        playerCol += dCol

        if (MazeData.grid[playerRow][playerCol] == 0) {
            startActivity(Intent(this, WinActivity::class.java))
            finish()
            return
        }

        updateUI()
    }

    private fun updateUI() {
        tvRoom.text = "Room [${playerRow}][${playerCol}]"

        val canUp    = MazeData.canMoveUp(playerRow, playerCol)
        val canDown  = MazeData.canMoveDown(playerRow, playerCol)
        val canLeft  = MazeData.canMoveLeft(playerRow, playerCol)
        val canRight = MazeData.canMoveRight(playerRow, playerCol)

        btnUp.isEnabled    = canUp
        btnDown.isEnabled  = canDown
        btnLeft.isEnabled  = canLeft
        btnRight.isEnabled = canRight

        btnUp.setBackgroundColor(if (canUp)    Color.rgb(76, 175, 80) else Color.GRAY)
        btnDown.setBackgroundColor(if (canDown)  Color.rgb(76, 175, 80) else Color.GRAY)
        btnLeft.setBackgroundColor(if (canLeft)  Color.rgb(76, 175, 80) else Color.GRAY)
        btnRight.setBackgroundColor(if (canRight) Color.rgb(76, 175, 80) else Color.GRAY)
    }
}
