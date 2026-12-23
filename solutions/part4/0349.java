import java.util.*;

class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> first = new HashSet<>();
        Set<Integer> result = new HashSet<>();

        for (int num : nums1) {
            first.add(num);
        }

        for (int num : nums2) {
            if (first.contains(num)) {
                result.add(num);
            }
        }

        int[] answer = new int[result.size()];
        int index = 0;

        for (int num : result) {
            answer[index++] = num;
        }

        return answer;
    }
}
