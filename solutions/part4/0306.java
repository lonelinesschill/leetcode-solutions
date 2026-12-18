class Solution {
    public boolean isAdditiveNumber(String num) {
        int n = num.length();

        // i = length of the first number (cannot exceed n / 2)
        for (int i = 1; i <= n / 2; i++) {
            // Leading zero check for the first number
            if (i > 1 && num.charAt(0) == '0') {
                break;
            }

            // j = length of the second number
            // The remaining string (n - i - j) must be at least max(i, j) digits long
            for (int j = 1; Math.max(i, j) <= n - i - j; j++) {
                // Leading zero check for the second number
                if (j > 1 && num.charAt(i) == '0') {
                    break;
                }

                String num1 = num.substring(0, i);
                String num2 = num.substring(i, i + j);

                if (isValid(num1, num2, i + j, num)) {
                    return true;
                }
            }
        }

        return false;
    }

    private boolean isValid(String num1, String num2, int start, String num) {
        while (start < num.length()) {
            String sum = addStrings(num1, num2);
            if (!num.startsWith(sum, start)) {
                return false;
            }
            start += sum.length();
            num1 = num2;
            num2 = sum;
        }
        return true;
    }

    // Adds two non-negative numbers represented as strings to prevent integer overflow
    private String addStrings(String num1, String num2) {
        StringBuilder sb = new StringBuilder();
        int i = num1.length() - 1;
        int j = num2.length() - 1;
        int carry = 0;

        while (i >= 0 || j >= 0 || carry > 0) {
            int sum = carry;
            if (i >= 0) sum += num1.charAt(i--) - '0';
            if (j >= 0) sum += num2.charAt(j--) - '0';
            sb.append(sum % 10);
            carry = sum / 10;
        }

        return sb.reverse().toString();
    }
}
