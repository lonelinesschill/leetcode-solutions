import java.util.Arrays;

class Solution {
    public int[] findRightInterval(int[][] intervals) {
        int n = intervals.length;
        int[] result = new int[n];
        
        int[][] startWithIndex = new int[n][2];
        for (int i = 0; i < n; i++) {
            startWithIndex[i][0] = intervals[i][0];
            startWithIndex[i][1] = i;
        }
        
        Arrays.sort(startWithIndex, (a, b) -> Integer.compare(a[0], b[0]));
        
        for (int i = 0; i < n; i++) {
            int end = intervals[i][1];
            int left = 0;
            int right = n - 1;
            int foundIndex = -1;
            
            while (left <= right) {
                int mid = left + (right - left) / 2;
                if (startWithIndex[mid][0] >= end) {
                    foundIndex = startWithIndex[mid][1];
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            }
            
            result[i] = foundIndex;
        }
        
        return result;
    }
}
