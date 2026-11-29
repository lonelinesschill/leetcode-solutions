class Solution {
    public double myPow(double x, int n) {
        long power = n;
        boolean isNegative = false;

        // Запоминаем знак, но сам x пока не переворачиваем
        if (power < 0) {
            isNegative = true;
            power = -power;
        }

        double ans = 1.0;

        while (power > 0) {
            if (power % 2 == 1) {
                ans = ans * x;
            }
            x = x * x;
            power = power / 2;
        }

        // Делим единицу на итоговый результат только в самом конце
        return isNegative ? 1.0 / ans : ans;
    }
}
