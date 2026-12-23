import java.util.*;

class Solution {
    private Map<String, PriorityQueue<String>> graph;
    private List<String> result;

    public List<String> findItinerary(List<List<String>> tickets) {
        graph = new HashMap<>();
        result = new ArrayList<>();

        for (List<String> ticket : tickets) {
            String from = ticket.get(0);
            String to = ticket.get(1);

            graph.putIfAbsent(from, new PriorityQueue<>());
            graph.get(from).offer(to);
        }

        dfs("JFK");

        Collections.reverse(result);
        return result;
    }

    private void dfs(String airport) {
        PriorityQueue<String> destinations = graph.get(airport);

        while (destinations != null && !destinations.isEmpty()) {
            String next = destinations.poll();
            dfs(next);
        }

        result.add(airport);
    }
}
