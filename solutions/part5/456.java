import java.util.Stack;

class Solution {
    public boolean find132pattern(int[] nums) {
        Stack<Integer> stack = new Stack<>();
        int third = Integer.MIN_VALUE; // Represents the '2' in 132

        // Iterate backwards so stack holds elements to the right
        for (int i = nums.length - 1; i >= 0; i--) {
            // If current element ('1') is smaller than '2', we found 132
            if (nums[i] < third) {
                return true;
            }

            // Pop elements smaller than current ('3') to maximize '2'
            while (!stack.isEmpty() && stack.peek() < nums[i]) {
                third = stack.pop();
            }

            stack.push(nums[i]);
        }
        return false;
    }
}
