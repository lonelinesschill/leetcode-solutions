class Solution {
    public String originalDigits(String s) {
        int[] charCounts = new int[26];
        for (int i = 0; i < s.length(); i++) {
            charCounts[s.charAt(i) - 'a']++;
        }

        int[] digitCounts = new int[10];

        digitCounts[0] = charCounts['z' - 'a'];
        digitCounts[2] = charCounts['w' - 'a'];
        digitCounts[4] = charCounts['u' - 'a'];
        digitCounts[6] = charCounts['x' - 'a'];
        digitCounts[8] = charCounts['g' - 'a'];

        digitCounts[3] = charCounts['h' - 'a'] - digitCounts[8];
        digitCounts[5] = charCounts['f' - 'a'] - digitCounts[4];
        digitCounts[7] = charCounts['s' - 'a'] - digitCounts[6];

        digitCounts[1] = charCounts['o' - 'a'] - digitCounts[0] - digitCounts[2] - digitCounts[4];
        digitCounts[9] = charCounts['i' - 'a'] - digitCounts[5] - digitCounts[6] - digitCounts[8];

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < digitCounts[i]; j++) {
                result.append(i);
            }
        }

        return result.toString();
    }
}
