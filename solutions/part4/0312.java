class Solution {
    public int maxCoins(int[] nums) {
        int n = nums.length;

        int[] values = new int[n + 2];
        values[0] = 1;
        values[n + 1] = 1;

        for (int i = 0; i < n; i++) {
            values[i + 1] = nums[i];
        }

        int[][] dp = new int[n + 2][n + 2];

        for (int length = 2; length < n + 2; length++) {
            for (int left = 0; left + length < n + 2; left++) {
                int right = left + length;

                for (int last = left + 1; last < right; last++) {
                    int coins = values[left] * values[last] * values[right];

                    coins += dp[left][last] + dp[last][right];

                    dp[left][right] = Math.max(dp[left][right], coins);
                }
            }
        }

        return dp[0][n + 1];
    }
}
