class Solution {
    public int lengthLongestPath(String input) {
        String[] lines = input.split("\n");
        int[] lengths = new int[lines.length + 1];

        int result = 0;

        for (String line : lines) {
            int depth = line.lastIndexOf("\t") + 1;
            int nameLength = line.length() - depth;

            lengths[depth + 1] = lengths[depth] + nameLength + 1;

            if (line.contains(".")) {
                result = Math.max(result, lengths[depth + 1] - 1);
            }
        }

        return result;
    }
}