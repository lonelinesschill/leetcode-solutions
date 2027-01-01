class Solution {
    public int countBattleships(char[][] board) {
        int count = 0;
        int rows = board.length;
        int cols = board[0].length;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (board[i][j] == 'X') {
                    boolean hasTop = (i > 0 && board[i - 1][j] == 'X');
                    boolean hasLeft = (j > 0 && board[i][j - 1] == 'X');

                    if (!hasTop && !hasLeft) {
                        count++;
                    }
                }
            }
        }

        return count;
    }
}
