package com.example.maze

object MazeData {
    var mazeArr = arrayOf(
        intArrayOf(26,  1,  4,  2),
        intArrayOf(12,  6, 10,  9),
        intArrayOf(12,  3, 12, 12),
        intArrayOf( 6,  3,  5,  0)
    )
    var numRows = mazeArr.size
    var numCols = mazeArr[0].size

    fun goLeft(r: Int, c: Int): Boolean {
        if ((mazeArr[r][c] and 1) != 0 && c - 1 >= 0) {
            return true
        }
        return false
    }

    fun goRight(r: Int, c: Int): Boolean {
        if ((mazeArr[r][c] and 2) != 0 && c + 1 < numCols) {
            return true
        }
        return false
    }

    fun goUp(r: Int, c: Int): Boolean {
        if ((mazeArr[r][c] and 4) != 0 && r - 1 >= 0) {
            return true
        }
        return false
    }

    fun goDown(r: Int, c: Int): Boolean {
        if ((mazeArr[r][c] and 8) != 0 && r + 1 < numRows) {
            return true
        }
        return false
    }

    fun getStart(): Pair<Int, Int> {
        var i = 0
        while (i < numRows) {
            var j = 0
            while (j < numCols) {
                if ((mazeArr[i][j] and 16) != 0) {
                    return Pair(i, j)
                }
                j++
            }
            i++
        }
        return Pair(0, 0)
    }
}
