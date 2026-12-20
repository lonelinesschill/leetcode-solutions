class Solution {
    public String removeDuplicateLetters(String s) {
        int[] lastIndex = new int[26];
        boolean[] used = new boolean[26];

        for (int i = 0; i < s.length(); i++) {
            lastIndex[s.charAt(i) - 'a'] = i;
        }

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);
            int index = current - 'a';

            if (used[index]) {
                continue;
            }

            while (result.length() > 0) {
                char last = result.charAt(result.length() - 1);
                int lastPosition = last - 'a';

                if (last > current && lastIndex[lastPosition] > i) {
                    result.deleteCharAt(result.length() - 1);
                    used[lastPosition] = false;
                } else {
                    break;
                }
            }

            result.append(current);
            used[index] = true;
        }

        return result.toString();
    }
}
