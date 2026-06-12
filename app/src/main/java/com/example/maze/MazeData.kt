package com.example.maze

object MazeData {

    val grid = arrayOf(
        intArrayOf(26,  8, 10,  9),
        intArrayOf(28,  1,  0, 12),
        intArrayOf(12, 10,  9, 13),
        intArrayOf( 6,  5,  6,  5)
    )

    val rows = grid.size
    val cols = grid[0].size

    fun canMoveLeft(row: Int, col: Int): Boolean {
        return (grid[row][col] and 1) != 0 && col - 1 >= 0
    }

    fun canMoveRight(row: Int, col: Int): Boolean {
        return (grid[row][col] and 2) != 0 && col + 1 < cols
    }

    fun canMoveUp(row: Int, col: Int): Boolean {
        return (grid[row][col] and 4) != 0 && row - 1 >= 0
    }

    fun canMoveDown(row: Int, col: Int): Boolean {
        return (grid[row][col] and 8) != 0 && row + 1 < rows
    }

    fun findStart(): Pair<Int, Int> {
        for (r in 0 until rows) {
            for (c in 0 until cols) {
                if ((grid[r][c] and 16) != 0) {
                    return Pair(r, c)
                }
            }
        }
        return Pair(0, 0)
    }
}
