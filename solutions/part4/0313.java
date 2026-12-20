class Solution {
    public int nthSuperUglyNumber(int n, int[] primes) {
        int[] dp = new int[n];
        int[] indexes = new int[primes.length];

        dp[0] = 1;

        for (int i = 1; i < n; i++) {
            long next = Long.MAX_VALUE;

            for (int j = 0; j < primes.length; j++) {
                long value = (long) dp[indexes[j]] * primes[j];
                next = Math.min(next, value);
            }

            dp[i] = (int) next;

            for (int j = 0; j < primes.length; j++) {
                long value = (long) dp[indexes[j]] * primes[j];

                if (value == next) {
                    indexes[j]++;
                }
            }
        }

        return dp[n - 1];
    }
}
