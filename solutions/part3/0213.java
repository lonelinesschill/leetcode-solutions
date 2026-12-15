class Solution {
    public int rob(int[] nums) {
        if (nums.length == 1) {
            return nums[0];
        }

        return Math.max(
            robRange(nums, 0, nums.length - 2),
            robRange(nums, 1, nums.length - 1)
        );
    }

    private int robRange(int[] nums, int start, int end) {
        int previous = 0;
        int current = 0;

        for (int i = start; i <= end; i++) {
            int temp = current;
            current = Math.max(current, previous + nums[i]);
            previous = temp;
        }

        return current;
    }
}
