import java.util.PriorityQueue;

class Solution {
    public int trapRainWater(int[][] heightMap) {
        if (heightMap == null || heightMap.length < 3 || heightMap[0].length < 3) {
            return 0;
        }

        int rows = heightMap.length;
        int cols = heightMap[0].length;
        boolean[][] visited = new boolean[rows][cols];
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[2] - b[2]);

        for (int r = 0; r < rows; r++) {
            visited[r][0] = true;
            visited[r][cols - 1] = true;
            minHeap.offer(new int[]{r, 0, heightMap[r][0]});
            minHeap.offer(new int[]{r, cols - 1, heightMap[r][cols - 1]});
        }

        for (int c = 1; c < cols - 1; c++) {
            visited[0][c] = true;
            visited[rows - 1][c] = true;
            minHeap.offer(new int[]{0, c, heightMap[0][c]});
            minHeap.offer(new int[]{rows - 1, c, heightMap[rows - 1][c]});
        }

        int totalWater = 0;
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        while (!minHeap.isEmpty()) {
            int[] cell = minHeap.poll();
            int r = cell[0];
            int c = cell[1];
            int currentHeight = cell[2];

            for (int[] dir : directions) {
                int nr = r + dir[0];
                int nc = c + dir[1];

                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && !visited[nr][nc]) {
                    visited[nr][nc] = true;
                    int neighborHeight = heightMap[nr][nc];
                    
                    if (neighborHeight < currentHeight) {
                        totalWater += currentHeight - neighborHeight;
                    }
                    
                    minHeap.offer(new int[]{nr, nc, Math.max(currentHeight, neighborHeight)});
                }
            }
        }

        return totalWater;
    }
}
