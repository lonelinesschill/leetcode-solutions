
import java.util.*;

class Solution {
    private Set<String> result = new HashSet<>();

    public List<String> removeInvalidParentheses(String s) {
        int leftRemove = 0;
        int rightRemove = 0;

        for (char c : s.toCharArray()) {
            if (c == '(') {
                leftRemove++;
            } else if (c == ')') {
                if (leftRemove > 0) {
                    leftRemove--;
                } else {
                    rightRemove++;
                }
            }
        }

        backtrack(s, 0, leftRemove, rightRemove, 0, 0, new StringBuilder());

        return new ArrayList<>(result);
    }

    private void backtrack(String s, int index, int leftRemove,
                           int rightRemove, int leftCount,
                           int rightCount, StringBuilder current) {

        if (index == s.length()) {
            if (leftRemove == 0 && rightRemove == 0) {
                result.add(current.toString());
            }
            return;
        }

        char c = s.charAt(index);

        if (c == '(' && leftRemove > 0) {
            backtrack(s, index + 1, leftRemove - 1, rightRemove,
                    leftCount, rightCount, current);
        }

        if (c == ')' && rightRemove > 0) {
            backtrack(s, index + 1, leftRemove, rightRemove - 1,
                    leftCount, rightCount, current);
        }

        current.append(c);

        if (c != '(' && c != ')') {
            backtrack(s, index + 1, leftRemove, rightRemove,
                    leftCount, rightCount, current);
        } else if (c == '(') {
            backtrack(s, index + 1, leftRemove, rightRemove,
                    leftCount + 1, rightCount, current);
        } else if (rightCount < leftCount) {
            backtrack(s, index + 1, leftRemove, rightRemove,
                    leftCount, rightCount + 1, current);
        }

        current.deleteCharAt(current.length() - 1);
    }
}
