class Solution {
    public int strongPasswordChecker(String password) {
        int n = password.length();
        boolean hasLower = false;
        boolean hasUpper = false;
        boolean hasDigit = false;

        for (int i = 0; i < n; i++) {
            char c = password.charAt(i);
            if (Character.isLowerCase(c)) {
                hasLower = true;
            } else if (Character.isUpperCase(c)) {
                hasUpper = true;
            } else if (Character.isDigit(c)) {
                hasDigit = true;
            }
        }

        int missingTypes = 0;
        if (!hasLower) missingTypes++;
        if (!hasUpper) missingTypes++;
        if (!hasDigit) missingTypes++;

        int replace = 0;
        int oneMod = 0;
        int twoMod = 0;

        int i = 2;
        while (i < n) {
            if (password.charAt(i) == password.charAt(i - 1) && password.charAt(i - 1) == password.charAt(i - 2)) {
                int length = 2;
                while (i < n && password.charAt(i) == password.charAt(i - 1)) {
                    length++;
                    i++;
                }
                replace += length / 3;
                if (length % 3 == 0) {
                    oneMod++;
                } else if (length % 3 == 1) {
                    twoMod++;
                }
            } else {
                i++;
            }
        }

        if (n < 6) {
            return Math.max(6 - n, missingTypes);
        }

        if (n <= 20) {
            return Math.max(replace, missingTypes);
        }

        int deleteCount = n - 20;

        int use1 = Math.min(oneMod, deleteCount);
        replace -= use1;
        deleteCount -= use1;

        int use2 = Math.min(twoMod * 2, deleteCount);
        replace -= use2 / 2;
        deleteCount -= use2;

        int use3 = Math.min(replace * 3, deleteCount);
        replace -= use3 / 3;

        return (n - 20) + Math.max(replace, missingTypes);
    }
}
