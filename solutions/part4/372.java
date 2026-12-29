class Solution {
    private static final int MOD = 1337;

    public int superPow(int a, int[] b) {
        a %= MOD;

        int result = 1;

        for (int digit : b) {
            result = (power(result, 10) * power(a, digit)) % MOD;
        }

        return result;
    }

    private int power(int a, int b) {
        int result = 1;

        while (b > 0) {
            if (b % 2 == 1) {
                result = (result * a) % MOD;
            }

            a = (a * a) % MOD;
            b /= 2;
        }

        return result;
    }
}