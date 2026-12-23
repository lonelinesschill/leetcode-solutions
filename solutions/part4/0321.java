class Solution {
    public int[] maxNumber(int[] nums1, int[] nums2, int k) {
        int[] result = new int[k];

        int start = Math.max(0, k - nums2.length);
        int end = Math.min(k, nums1.length);

        for (int i = start; i <= end; i++) {
            int[] first = maxSubsequence(nums1, i);
            int[] second = maxSubsequence(nums2, k - i);

            int[] merged = merge(first, second);

            if (compare(merged, 0, result, 0) > 0) {
                result = merged;
            }
        }

        return result;
    }

    private int[] maxSubsequence(int[] nums, int k) {
        int[] stack = new int[k];
        int size = 0;
        int remove = nums.length - k;

        for (int num : nums) {
            while (size > 0 && remove > 0 && stack[size - 1] < num) {
                size--;
                remove--;
            }

            if (size < k) {
                stack[size++] = num;
            } else {
                remove--;
            }
        }

        return stack;
    }

    private int[] merge(int[] first, int[] second) {
        int[] result = new int[first.length + second.length];

        int i = 0;
        int j = 0;

        for (int p = 0; p < result.length; p++) {
            if (compare(first, i, second, j) > 0) {
                result[p] = first[i++];
            } else {
                result[p] = second[j++];
            }
        }

        return result;
    }

    private int compare(int[] first, int i, int[] second, int j) {
        while (i < first.length && j < second.length) {
            if (first[i] != second[j]) {
                return first[i] - second[j];
            }

            i++;
            j++;
        }

        return (first.length - i) - (second.length - j);
    }
}
