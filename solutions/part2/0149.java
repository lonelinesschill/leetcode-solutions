class Solution {
    public int maxPoints(int[][] points) {
        int n = points.length;
        if (n <= 2) {
            return n;
        }
        int best = 1;

        for (int i = 0; i < n; i++) {
            Map<String, Integer> counts = new HashMap<>();
            int localMax = 0;
            for (int j = i + 1; j < n; j++) {
                int dy = points[j][1] - points[i][1];
                int dx = points[j][0] - points[i][0];
                String key;
                if (dx == 0) {
                    key = "1/0";
                } else if (dy == 0) {
                    key = "0/1";
                } else {
                    if (dx < 0) {
                        dx = -dx;
                        dy = -dy;
                    }
                    int g = gcd(Math.abs(dy), dx);
                    key = (dy / g) + "/" + (dx / g);
                }
                int c = counts.getOrDefault(key, 0) + 1;
                counts.put(key, c);
                localMax = Math.max(localMax, c);
            }
            best = Math.max(best, localMax + 1);
        }
        return best;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a;
    }
}
