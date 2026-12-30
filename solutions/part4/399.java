import java.util.*;

class Solution {
    private Map<String, Map<String, Double>> graph;

    public double[] calcEquation(
            List<List<String>> equations,
            double[] values,
            List<List<String>> queries) {

        graph = new HashMap<>();

        for (int i = 0; i < equations.size(); i++) {
            String a = equations.get(i).get(0);
            String b = equations.get(i).get(1);

            graph.putIfAbsent(a, new HashMap<>());
            graph.putIfAbsent(b, new HashMap<>());

            graph.get(a).put(b, values[i]);
            graph.get(b).put(a, 1.0 / values[i]);
        }

        double[] result = new double[queries.size()];

        for (int i = 0; i < queries.size(); i++) {
            String start = queries.get(i).get(0);
            String end = queries.get(i).get(1);

            result[i] = dfs(start, end, new HashSet<>());
        }

        return result;
    }

    private double dfs(String current, String target, Set<String> visited) {
        if (!graph.containsKey(current) || !graph.containsKey(target)) {
            return -1.0;
        }

        if (current.equals(target)) {
            return 1.0;
        }

        visited.add(current);

        for (String next : graph.get(current).keySet()) {
            if (!visited.contains(next)) {
                double result = dfs(next, target, visited);

                if (result != -1.0) {
                    return graph.get(current).get(next) * result;
                }
            }
        }

        return -1.0;
    }
}