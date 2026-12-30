class Solution {
    public int kthSmallest(int[][] matrix, int k) {
        int n = matrix.length;

        int left = matrix[0][0];
        int right = matrix[n - 1][n - 1];

        while (left < right) {
            int middle = left + (right - left) / 2;

            if (countLessOrEqual(matrix, middle) < k) {
                left = middle + 1;
            } else {
                right = middle;
            }
        }

        return left;
    }

    private int countLessOrEqual(int[][] matrix, int value) {
        int n = matrix.length;
        int row = n - 1;
        int col = 0;
        int count = 0;

        while (row >= 0 && col < n) {
            if (matrix[row][col] <= value) {
                count += row + 1;
                col++;
            } else {
                row--;
            }
        }

        return count;
    }
}