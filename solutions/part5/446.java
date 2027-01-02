import java.util.HashMap;
import java.util.Map;

class Solution {
    public int numberOfArithmeticSlices(int[] nums) {
        int n = nums.length;
        int totalSlices = 0;
        Map<Long, Integer>[] dp = new HashMap[n];

        for (int i = 0; i < n; i++) {
            dp[i] = new HashMap<>();
            for (int j = 0; j < i; j++) {
                long diff = (long) nums[i] - nums[j];
                int prevCount = dp[j].getOrDefault(diff, 0);

                totalSlices += prevCount;
                dp[i].put(diff, dp[i].getOrDefault(diff, 0) + prevCount + 1);
            }
        }
        return totalSlices;
    }
}
