class Solution {
    private List<List<Integer>> result = new ArrayList<>();

    public List<List<Integer>> combinationSum3(int k, int n) {
        backtrack(k, n, 1, new ArrayList<>());
        return result;
    }

    private void backtrack(int k, int remaining, int start, List<Integer> current) {
        if (current.size() == k && remaining == 0) {
            result.add(new ArrayList<>(current));
            return;
        }

        if (current.size() >= k || remaining <= 0) {
            return;
        }

        for (int i = start; i <= 9; i++) {
            current.add(i);

            backtrack(k, remaining - i, i + 1, current);

            current.remove(current.size() - 1);
        }
    }
}
