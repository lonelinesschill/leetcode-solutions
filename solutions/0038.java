class Solution {
    public String countAndSay(int n) {
        String s = "1";

        for (int step = 1; step < n; step++) {
            StringBuilder next = new StringBuilder();
            int count = 1;

            for (int i = 1; i < s.length(); i++) {
                if (s.charAt(i) == s.charAt(i - 1)) {
                    count++;
                } else {
                    next.append(count).append(s.charAt(i - 1));
                    count = 1;
                }
            }
            next.append(count).append(s.charAt(s.length() - 1));
            s = next.toString();
        }

        return s;
    }
}
