class Solution {
    public int countDigitOne(int n) {
        long result = 0;

        for (long factor = 1; factor <= n; factor *= 10) {
            long lower = n % factor;
            long current = (n / factor) % 10;
            long higher = n / (factor * 10);

            if (current == 0) {
                result += higher * factor;
            } else if (current == 1) {
                result += higher * factor + lower + 1;
            } else {
                result += (higher + 1) * factor;
            }
        }

        return (int) result;
    }
}
