class Solution {
    public int[] singleNumber(int[] nums) {
        // 1. XOR all numbers to get (a ^ b), where a and b are the two unique numbers
        int xorSum = 0;
        for (int num : nums) {
            xorSum ^= num;
        }

        // 2. Isolate the rightmost set bit (1) where a and b differ
        // Note: In two's complement, (xorSum & -xorSum) safely isolates the lowest set bit,
        // even when xorSum == Integer.MIN_VALUE (-2^31).
        int diffBit = xorSum & -xorSum;

        // 3. Partition numbers into two groups based on diffBit and XOR each group
        int[] result = new int[2];
        for (int num : nums) {
            if ((num & diffBit) == 0) {
                result[0] ^= num; // Bit is 0
            } else {
                result[1] ^= num; // Bit is 1
            }
        }

        return result;
    }
}
