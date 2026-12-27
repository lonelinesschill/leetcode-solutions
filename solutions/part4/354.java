import java.util.*;

class Solution {
    public int maxEnvelopes(int[][] envelopes) {
        Arrays.sort(envelopes, (a, b) -> {
            if (a[0] == b[0]) {
                return b[1] - a[1];
            }

            return a[0] - b[0];
        });

        int[] dp = new int[envelopes.length];
        int size = 0;

        for (int[] envelope : envelopes) {
            int height = envelope[1];

            int left = 0;
            int right = size;

            while (left < right) {
                int middle = left + (right - left) / 2;

                if (dp[middle] < height) {
                    left = middle + 1;
                } else {
                    right = middle;
                }
            }

            dp[left] = height;

            if (left == size) {
                size++;
            }
        }

        return size;
    }
}