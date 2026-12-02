import java.util.*;

class Solution {
    public int[][] merge(int[][] intervals) {
        if (intervals.length <= 1) return intervals;

        // Step 1: sort by start
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        List<int[]> result = new ArrayList<>();

        // Step 2: initialize with first interval
        int[] current = intervals[0];
        result.add(current);

        for (int[] interval : intervals) {
            int currEnd = current[1];
            int nextStart = interval[0];
            int nextEnd = interval[1];

            if (nextStart <= currEnd) {
                // merge
                current[1] = Math.max(currEnd, nextEnd);
            } else {
                // no overlap → add new interval
                current = interval;
                result.add(current);
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}
