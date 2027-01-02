class Solution {
    public int findKthNumber(int n, int k) {
        int curr = 1;
        k--; // We start at 1, so we need k - 1 more steps

        while (k > 0) {
            long steps = countSteps(n, curr, curr + 1);
            if (steps <= k) {
                curr++;      // Move to the next sibling prefix
                k -= steps;
            } else {
                curr *= 10;  // Dive deeper into the current prefix tree
                k--;
            }
        }
        return curr;
    }

    private long countSteps(int n, long prefix1, long prefix2) {
        long steps = 0;
        while (prefix1 <= n) {
            steps += Math.min((long) n + 1, prefix2) - prefix1;
            prefix1 *= 10;
            prefix2 *= 10;
        }
        return steps;
    }
}
