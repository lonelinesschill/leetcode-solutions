class Solution {
    private long[] sums;
    private long lower;
    private long upper;

    public int countRangeSum(int[] nums, int lower, int upper) {
        this.lower = lower;
        this.upper = upper;

        int n = nums.length;
        sums = new long[n + 1];

        for (int i = 0; i < n; i++) {
            sums[i + 1] = sums[i] + nums[i];
        }

        return mergeSort(0, n);
    }

    private int mergeSort(int left, int right) {
        if (left >= right) {
            return 0;
        }

        int middle = left + (right - left) / 2;

        int count = mergeSort(left, middle);
        count += mergeSort(middle + 1, right);

        int low = middle + 1;
        int high = middle + 1;

        for (int i = left; i <= middle; i++) {
            while (low <= right && sums[low] - sums[i] < lower) {
                low++;
            }

            while (high <= right && sums[high] - sums[i] <= upper) {
                high++;
            }

            count += high - low;
        }

        long[] temp = new long[right - left + 1];

        int i = left;
        int j = middle + 1;
        int position = 0;

        while (i <= middle && j <= right) {
            if (sums[i] <= sums[j]) {
                temp[position++] = sums[i++];
            } else {
                temp[position++] = sums[j++];
            }
        }

        while (i <= middle) {
            temp[position++] = sums[i++];
        }

        while (j <= right) {
            temp[position++] = sums[j++];
        }

        for (int k = 0; k < temp.length; k++) {
            sums[left + k] = temp[k];
        }

        return count;
    }
}
