import java.util.ArrayList;
import java.util.List;

class Solution {
    private int[] counts;
    private int[] indices;

    public List<Integer> countSmaller(int[] nums) {
        int n = nums.length;
        counts = new int[n];
        indices = new int[n];
        
        // Store original indices so we can map counts back to the right position
        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }
        
        mergeSort(nums, 0, n - 1);
        
        List<Integer> result = new ArrayList<>(n);
        for (int count : counts) {
            result.add(count);
        }
        return result;
    }

    private void mergeSort(int[] nums, int left, int right) {
        if (left >= right) {
            return;
        }
        
        int mid = left + (right - left) / 2;
        mergeSort(nums, left, mid);
        mergeSort(nums, mid + 1, right);
        merge(nums, left, mid, right);
    }

    private void merge(int[] nums, int left, int mid, int right) {
        int[] tempIndices = new int[right - left + 1];
        int i = left;      // Pointer for left half
        int j = mid + 1;   // Pointer for right half
        int k = 0;         // Pointer for tempIndices
        int rightCount = 0; // Tracks elements from right half smaller than current left element

        while (i <= mid && j <= right) {
            if (nums[indices[j]] < nums[indices[i]]) {
                // Right element is smaller: move it and increment rightCount
                tempIndices[k++] = indices[j++];
                rightCount++;
            } else {
                // Left element is smaller or equal: add accumulated rightCount to its result
                counts[indices[i]] += rightCount;
                tempIndices[k++] = indices[i++];
            }
        }

        // Clean up remaining elements in the left half
        while (i <= mid) {
            counts[indices[i]] += rightCount;
            tempIndices[k++] = indices[i++];
        }

        // Clean up remaining elements in the right half
        while (j <= right) {
            tempIndices[k++] = indices[j++];
        }

        // Copy sorted indices back into the main indices array
        System.arraycopy(tempIndices, 0, indices, left, tempIndices.length);
    }
}
