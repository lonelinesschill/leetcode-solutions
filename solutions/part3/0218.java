class Solution {
    public List<List<Integer>> getSkyline(int[][] buildings) {
        List<int[]> events = new ArrayList<>();

        for (int[] building : buildings) {
            events.add(new int[]{building[0], -building[2]});
            events.add(new int[]{building[1], building[2]});
        }

        Collections.sort(events, (a, b) -> {
            if (a[0] != b[0]) {
                return a[0] - b[0];
            }

            return a[1] - b[1];
        });

        TreeMap<Integer, Integer> heights = new TreeMap<>();
        heights.put(0, 1);

        List<List<Integer>> result = new ArrayList<>();
        int previous = 0;

        for (int[] event : events) {
            int height = event[1];

            if (height < 0) {
                heights.put(-height, heights.getOrDefault(-height, 0) + 1);
            } else {
                int count = heights.get(height);

                if (count == 1) {
                    heights.remove(height);
                } else {
                    heights.put(height, count - 1);
                }
            }

            int current = heights.lastKey();

            if (current != previous) {
                result.add(Arrays.asList(event[0], current));
                previous = current;
            }
        }

        return result;
    }
}
