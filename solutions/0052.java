import java.util.*;

class Solution {
    public int totalNQueens(int n) {
        char[][] board = new char[n][n];
        for (int r = 0; r < n; r++) {
            Arrays.fill(board[r], '.');
        }
        return backtrack(0, board);
    }
    
    private int backtrack(int row, char[][] board) {
        if (row == board.length) {
            return 1;
        }
        
        int count = 0;
        for (int col = 0; col < board.length; col++) {
            if (isSafe(board, row, col)) {
                board[row][col] = 'Q';
                count += backtrack(row + 1, board);
                board[row][col] = '.';
            }
        }
        return count;
    }
    
    private boolean isSafe(char[][] board, int row, int col) {
        for (int r = row - 1; r >= 0; r--) {
            if (board[r][col] == 'Q') {
                return false;
            }
        }
        
        for (int r = row - 1, c = col - 1; r >= 0 && c >= 0; r--, c--) {
            if (board[r][c] == 'Q') {
                return false;
            }
        }
        
        for (int r = row - 1, c = col + 1; r >= 0 && c < board.length; r--, c++) {
            if (board[r][c] == 'Q') {
                return false;
            }
        }
        
        return true;
    }
}
