class Solution {
    private String[] belowTwenty = {
        "", "One", "Two", "Three", "Four", "Five",
        "Six", "Seven", "Eight", "Nine", "Ten",
        "Eleven", "Twelve", "Thirteen", "Fourteen",
        "Fifteen", "Sixteen", "Seventeen", "Eighteen",
        "Nineteen"
    };

    private String[] tens = {
        "", "", "Twenty", "Thirty", "Forty",
        "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"
    };

    private String[] thousands = {
        "", "Thousand", "Million", "Billion"
    };

    public String numberToWords(int num) {
        if (num == 0) {
            return "Zero";
        }

        String result = "";
        int index = 0;

        while (num > 0) {
            if (num % 1000 != 0) {
                result = convert(num % 1000) +
                    thousands[index] + " " + result;
            }

            num /= 1000;
            index++;
        }

        return result.trim();
    }

    private String convert(int num) {
        if (num == 0) {
            return "";
        }

        if (num < 20) {
            return belowTwenty[num] + " ";
        }

        if (num < 100) {
            return tens[num / 10] + " " + convert(num % 10);
        }

        return belowTwenty[num / 100] + " Hundred " +
            convert(num % 100);
    }
}
