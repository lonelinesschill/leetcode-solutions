import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(0, nums, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int start, int[] nums, List<Integer> current, List<List<Integer>> result) {
        // Every recursion state represents a valid subset, so snapshot it immediately
        result.add(new ArrayList<>(current));

        for (int i = start; i < nums.length; i++) {
            // 1. Choose: include nums[i] in the current subset
            current.add(nums[i]);
            
            // 2. Explore: move to the next index to avoid duplicate combinations
            backtrack(i + 1, nums, current, result);
            
            // 3. Un-choose (Backtrack): remove nums[i] to try the next branch
            current.remove(current.size() - 1);
        }
    }
}
