import java.util.*;

class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        // adjacency list: course -> list of courses that depend on it
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());
        }
        
        int[] inDegree = new int[numCourses];
        
        // Build the graph: prerequisites[i] = [a, b] means b -> a (take b before a)
        for (int[] pre : prerequisites) {
            int a = pre[0]; // course to take
            int b = pre[1]; // prerequisite
            graph.get(b).add(a);
            inDegree[a]++;
        }
        
        // Initialize queue with all courses having no prerequisites
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }
        
        int coursesTaken = 0;
        
        while (!queue.isEmpty()) {
            int current = queue.poll();
            coursesTaken++;
            
            for (int next : graph.get(current)) {
                inDegree[next]--;
                if (inDegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        
        return coursesTaken == numCourses;
    }
}
