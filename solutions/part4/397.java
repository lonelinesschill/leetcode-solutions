class Solution {
    public int integerReplacement(int n) {
        long number = n;
        int steps = 0;

        while (number != 1) {
            if (number % 2 == 0) {
                number /= 2;
            } else if (number == 3 || number % 4 == 1) {
                number--;
            } else {
                number++;
            }

            steps++;
        }

        return steps;
    }
}