class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        // Ensure nums1 is the smaller array for binary search efficiency
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }
        
        int m = nums1.length;
        int n = nums2.length;
        int low = 0, high = m;
        
        while (low <= high) {
            int i = low + (high - low) / 2; // partition index in nums1
            int j = (m + n + 1) / 2 - i;     // partition index in nums2
            
            // Boundary values, using -inf/+inf for out-of-range
            int nums1Left = (i == 0) ? Integer.MIN_VALUE : nums1[i - 1];
            int nums1Right = (i == m) ? Integer.MAX_VALUE : nums1[i];
            int nums2Left = (j == 0) ? Integer.MIN_VALUE : nums2[j - 1];
            int nums2Right = (j == n) ? Integer.MAX_VALUE : nums2[j];
            
            if (nums1Left <= nums2Right && nums2Left <= nums1Right) {
                // Valid partition found
                if ((m + n) % 2 == 1) {
                    // Odd total length: median is the max of the left side
                    return Math.max(nums1Left, nums2Left);
                } else {
                    // Even total length: median is avg of max(left) and min(right)
                    int maxLeft = Math.max(nums1Left, nums2Left);
                    int minRight = Math.min(nums1Right, nums2Right);
                    return (maxLeft + minRight) / 2.0;
                }
            } else if (nums1Left > nums2Right) {
                high = i - 1; // too many elements from nums1's left, move partition left
            } else {
                low = i + 1; // too few elements from nums1's left, move partition right
            }
        }
        
        throw new IllegalArgumentException("Input arrays are not sorted properly");
    }
}
