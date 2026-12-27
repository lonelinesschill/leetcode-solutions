import java.util.*;

class SummaryRanges {

    private TreeMap<Integer, int[]> map;

    public SummaryRanges() {
        map = new TreeMap<>();
    }

    public void addNum(int val) {
        if (map.containsKey(val)) return;

        Integer leftKey = map.floorKey(val);
        Integer rightKey = map.ceilingKey(val);

        int start = val;
        int end = val;

        // merge with left interval if adjacent/overlapping
        if (leftKey != null && map.get(leftKey)[1] + 1 >= val) {
            start = leftKey;
            end = Math.max(end, map.get(leftKey)[1]);
            map.remove(leftKey);
        }

        // merge with right interval if adjacent/overlapping
        if (rightKey != null && rightKey - 1 <= val) {
            end = Math.max(end, map.get(rightKey)[1]);
            map.remove(rightKey);
        }

        map.put(start, new int[]{start, end});
    }

    public int[][] getIntervals() {
        int[][] res = new int[map.size()][2];
        int i = 0;

        for (int[] interval : map.values()) {
            res[i++] = interval;
        }

        return res;
    }
}