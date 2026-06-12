package com.example.maze

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class GameActivity : AppCompatActivity() {

    var curRow = 0
    var curCol = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_game)

        val pos = MazeData.getStart()
        curRow = pos.first
        curCol = pos.second

        val roomText = findViewById<TextView>(R.id.tvRoom)
        val upBtn    = findViewById<Button>(R.id.btnUp)
        val downBtn  = findViewById<Button>(R.id.btnDown)
        val leftBtn  = findViewById<Button>(R.id.btnLeft)
        val rightBtn = findViewById<Button>(R.id.btnRight)

        // show starting room
        roomText.text = "Room [$curRow][$curCol]"

        upBtn.isEnabled    = MazeData.goUp(curRow, curCol)
        downBtn.isEnabled  = MazeData.goDown(curRow, curCol)
        leftBtn.isEnabled  = MazeData.goLeft(curRow, curCol)
        rightBtn.isEnabled = MazeData.goRight(curRow, curCol)

        upBtn.setBackgroundColor(if (MazeData.goUp(curRow, curCol)) Color.rgb(76, 175, 80) else Color.GRAY)
        downBtn.setBackgroundColor(if (MazeData.goDown(curRow, curCol)) Color.rgb(76, 175, 80) else Color.GRAY)
        leftBtn.setBackgroundColor(if (MazeData.goLeft(curRow, curCol)) Color.rgb(76, 175, 80) else Color.GRAY)
        rightBtn.setBackgroundColor(if (MazeData.goRight(curRow, curCol)) Color.rgb(76, 175, 80) else Color.GRAY)

        upBtn.setOnClickListener {
            curRow = curRow - 1
            // check if exit
            if (MazeData.mazeArr[curRow][curCol] == 0) {
                startActivity(Intent(this, WinActivity::class.java))
                finish()
                return@setOnClickListener
            }
            roomText.text = "Room [$curRow][$curCol]"
            upBtn.isEnabled    = MazeData.goUp(curRow, curCol)
            downBtn.isEnabled  = MazeData.goDown(curRow, curCol)
            leftBtn.isEnabled  = MazeData.goLeft(curRow, curCol)
            rightBtn.isEnabled = MazeData.goRight(curRow, curCol)
            upBtn.setBackgroundColor(if (MazeData.goUp(curRow, curCol)) Color.rgb(76, 175, 80) else Color.GRAY)
            downBtn.setBackgroundColor(if (MazeData.goDown(curRow, curCol)) Color.rgb(76, 175, 80) else Color.GRAY)
            leftBtn.setBackgroundColor(if (MazeData.goLeft(curRow, curCol)) Color.rgb(76, 175, 80) else Color.GRAY)
            rightBtn.setBackgroundColor(if (MazeData.goRight(curRow, curCol)) Color.rgb(76, 175, 80) else Color.GRAY)
        }

        downBtn.setOnClickListener {
            curRow = curRow + 1
            if (MazeData.mazeArr[curRow][curCol] == 0) {
                startActivity(Intent(this, WinActivity::class.java))
                finish()
                return@setOnClickListener
            }
            roomText.text = "Room [$curRow][$curCol]"
            upBtn.isEnabled    = MazeData.goUp(curRow, curCol)
            downBtn.isEnabled  = MazeData.goDown(curRow, curCol)
            leftBtn.isEnabled  = MazeData.goLeft(curRow, curCol)
            rightBtn.isEnabled = MazeData.goRight(curRow, curCol)
            upBtn.setBackgroundColor(if (MazeData.goUp(curRow, curCol)) Color.rgb(76, 175, 80) else Color.GRAY)
            downBtn.setBackgroundColor(if (MazeData.goDown(curRow, curCol)) Color.rgb(76, 175, 80) else Color.GRAY)
            leftBtn.setBackgroundColor(if (MazeData.goLeft(curRow, curCol)) Color.rgb(76, 175, 80) else Color.GRAY)
            rightBtn.setBackgroundColor(if (MazeData.goRight(curRow, curCol)) Color.rgb(76, 175, 80) else Color.GRAY)
        }

        leftBtn.setOnClickListener {
            curCol = curCol - 1
            if (MazeData.mazeArr[curRow][curCol] == 0) {
                startActivity(Intent(this, WinActivity::class.java))
                finish()
                return@setOnClickListener
            }
            roomText.text = "Room [$curRow][$curCol]"
            upBtn.isEnabled    = MazeData.goUp(curRow, curCol)
            downBtn.isEnabled  = MazeData.goDown(curRow, curCol)
            leftBtn.isEnabled  = MazeData.goLeft(curRow, curCol)
            rightBtn.isEnabled = MazeData.goRight(curRow, curCol)
            upBtn.setBackgroundColor(if (MazeData.goUp(curRow, curCol)) Color.rgb(76, 175, 80) else Color.GRAY)
            downBtn.setBackgroundColor(if (MazeData.goDown(curRow, curCol)) Color.rgb(76, 175, 80) else Color.GRAY)
            leftBtn.setBackgroundColor(if (MazeData.goLeft(curRow, curCol)) Color.rgb(76, 175, 80) else Color.GRAY)
            rightBtn.setBackgroundColor(if (MazeData.goRight(curRow, curCol)) Color.rgb(76, 175, 80) else Color.GRAY)
        }

        rightBtn.setOnClickListener {
            curCol = curCol + 1
            if (MazeData.mazeArr[curRow][curCol] == 0) {
                startActivity(Intent(this, WinActivity::class.java))
                finish()
                return@setOnClickListener
            }
            roomText.text = "Room [$curRow][$curCol]"
            upBtn.isEnabled    = MazeData.goUp(curRow, curCol)
            downBtn.isEnabled  = MazeData.goDown(curRow, curCol)
            leftBtn.isEnabled  = MazeData.goLeft(curRow, curCol)
            rightBtn.isEnabled = MazeData.goRight(curRow, curCol)
            upBtn.setBackgroundColor(if (MazeData.goUp(curRow, curCol)) Color.rgb(76, 175, 80) else Color.GRAY)
            downBtn.setBackgroundColor(if (MazeData.goDown(curRow, curCol)) Color.rgb(76, 175, 80) else Color.GRAY)
            leftBtn.setBackgroundColor(if (MazeData.goLeft(curRow, curCol)) Color.rgb(76, 175, 80) else Color.GRAY)
            rightBtn.setBackgroundColor(if (MazeData.goRight(curRow, curCol)) Color.rgb(76, 175, 80) else Color.GRAY)
        }
    }
}
