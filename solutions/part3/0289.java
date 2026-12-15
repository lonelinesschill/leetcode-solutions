class Solution {
    public void gameOfLife(int[][] board) {
        int rows = board.length;
        int cols = board[0].length;

        int[][] directions = {
            {-1, -1}, {-1, 0}, {-1, 1},
            {0, -1},           {0, 1},
            {1, -1},  {1, 0},  {1, 1}
        };

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                int neighbors = 0;

                for (int[] direction : directions) {
                    int r = i + direction[0];
                    int c = j + direction[1];

                    if (r >= 0 && r < rows && c >= 0 && c < cols) {
                        if (Math.abs(board[r][c]) == 1) {
                            neighbors++;
                        }
                    }
                }

                if (board[i][j] == 1) {
                    if (neighbors < 2 || neighbors > 3) {
                        board[i][j] = -1;
                    }
                } else {
                    if (neighbors == 3) {
                        board[i][j] = 2;
                    }
                }
            }
        }

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (board[i][j] == -1) {
                    board[i][j] = 0;
                } else if (board[i][j] == 2) {
                    board[i][j] = 1;
                }
            }
        }
    }
}
