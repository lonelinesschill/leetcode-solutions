import java.util.*;

class Solution {
    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        List<List<String>> result = new ArrayList<>();
        Set<String> dict = new HashSet<>(wordList);
        
        // If endWord is not in the dictionary, no valid transformation exists
        if (!dict.contains(endWord)) {
            return result;
        }

        // Map to store the shortest distance from beginWord to each visited word
        Map<String, Integer> distance = new HashMap<>();
        // Adjacency list storing valid predecessors for backtracking
        Map<String, List<String>> parents = new HashMap<>();

        bfs(beginWord, endWord, dict, distance, parents);

        // If endWord was never reached, return empty list
        if (!distance.containsKey(endWord)) {
            return result;
        }

        // Backtrack from endWord to beginWord using DFS
        LinkedList<String> path = new LinkedList<>();
        path.add(endWord);
        dfs(endWord, beginWord, parents, path, result);

        return result;
    }

    private void bfs(String beginWord, String endWord, Set<String> dict,
                     Map<String, Integer> distance, Map<String, List<String>> parents) {
        Queue<String> queue = new LinkedList<>();
        queue.offer(beginWord);
        distance.put(beginWord, 0);

        boolean foundEnd = false;

        while (!queue.isEmpty() && !foundEnd) {
            int size = queue.size();
            
            for (int i = 0; i < size; i++) {
                String current = queue.poll();
                int currentDist = distance.get(current);

                for (String neighbor : getNeighbors(current, dict)) {
                    parents.computeIfAbsent(neighbor, k -> new ArrayList<>()).add(current);

                    // If neighbor hasn't been visited yet, record its distance and enqueue
                    if (!distance.containsKey(neighbor)) {
                        distance.put(neighbor, currentDist + 1);
                        if (neighbor.equals(endWord)) {
                            foundEnd = true;
                        } else {
                            queue.offer(neighbor);
                        }
                    } else if (distance.get(neighbor) != currentDist + 1) {
                        // Remove non-shortest parent links added above
                        parents.get(neighbor).remove(parents.get(neighbor).size() - 1);
                    }
                }
            }
        }
    }

    private void dfs(String current, String beginWord, Map<String, List<String>> parents,
                     LinkedList<String> path, List<List<String>> result) {
        if (current.equals(beginWord)) {
            result.add(new ArrayList<>(path));
            return;
        }

        if (!parents.containsKey(current)) {
            return;
        }

        for (String parent : parents.get(current)) {
            path.addFirst(parent);
            dfs(parent, beginWord, parents, path, result);
            path.removeFirst();
        }
    }

    private List<String> getNeighbors(String word, Set<String> dict) {
        List<String> neighbors = new ArrayList<>();
        char[] chars = word.toCharArray();

        for (int i = 0; i < chars.length; i++) {
            char originalChar = chars[i];
            for (char c = 'a'; c <= 'z'; c++) {
                if (c == originalChar) continue;
                chars[i] = c;
                String nextWord = new String(chars);
                if (dict.contains(nextWord)) {
                    neighbors.add(nextWord);
                }
            }
            chars[i] = originalChar;
        }
        return neighbors;
    }
}
