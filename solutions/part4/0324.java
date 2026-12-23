import java.util.Arrays;

class Solution {
    public void wiggleSort(int[] nums) {
        int[] sorted = nums.clone();
        Arrays.sort(sorted);

        int n = nums.length;
        int middle = (n - 1) / 2;
        int end = n - 1;

        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) {
                nums[i] = sorted[middle--];
            } else {
                nums[i] = sorted[end--];
            }
        }
    }
}
