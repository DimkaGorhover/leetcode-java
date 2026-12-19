package org.gd.leetcode.p0130;

import org.gd.leetcode.common.LeetCode;

/**
 * <a href="https://leetcode.com/problems/surrounded-regions/">LeetCode #130: Surrounded Regions</a>
 *
 * @author Horkhover Dmytro
 * @since 2026-12-19
 */
@LeetCode(
        name = "Surrounded Regions",
        state = LeetCode.State.TODO,
        difficulty = LeetCode.Level.MEDIUM,
        tags = {
                LeetCode.Tags.ARRAY,
                LeetCode.Tags.DEPTH_FIRST_SEARCH,
                LeetCode.Tags.BREADTH_FIRST_SEARCH,
                LeetCode.Tags.UNION_FIND,
                LeetCode.Tags.MATRIX,
        }
)
class Solution {
    public void solve(char[][] board) {
        var rows = board.length;
        var cols = board[0].length;

        for (int row = 0; row < rows; row++) {
            connect(board, row, 0);
            connect(board, row, cols - 1);
        }

        for (int col = 0; col < cols; col++) {
            connect(board, 0, col);
            connect(board, rows - 1, col);
        }

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                if (board[row][col] == 'O') {
                    board[row][col] = 'X';
                }
                if (board[row][col] == '#') {
                    board[row][col] = 'O';
                }
            }
        }
    }

    void connect(char[][] board, int row, int col) {
        var rows = board.length;
        var cols = board[0].length;

        if (row < 0 || row >= rows || col < 0 || col >= cols || board[row][col] != 'O') {
            return;
        }

        board[row][col] = '#';

        connect(board, row, col - 1);
        connect(board, row - 1, col);
        connect(board, row, col + 1);
        connect(board, row + 1, col);
    }
}
