class Solution {
    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
        TreeSet<Long> set = new TreeSet<>();

        for (int i = 0; i < nums.length; i++) {
            long num = nums[i];

            Long lower = set.floor(num);
            Long higher = set.ceiling(num);

            if (lower != null && num - lower <= valueDiff) {
                return true;
            }

            if (higher != null && higher - num <= valueDiff) {
                return true;
            }

            set.add(num);

            if (set.size() > indexDiff) {
                set.remove((long) nums[i - indexDiff]);
            }
        }

        return false;
    }
}
