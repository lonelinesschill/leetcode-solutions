class Solution {
    public int findNthDigit(int n) {
        long length = 1;
        long count = 9;
        long start = 1;

        while (n > length * count) {
            n -= length * count;

            length++;
            count *= 10;
            start *= 10;
        }

        long number = start + (n - 1) / length;
        int digitIndex = (int) ((n - 1) % length);

        String result = String.valueOf(number);

        return result.charAt(digitIndex) - '0';
    }
}