import java.util.*;

class Solution {
    private int index;

    public NestedInteger deserialize(String s) {
        index = 0;
        return parse(s);
    }

    private NestedInteger parse(String s) {
        if (s.charAt(index) != '[') {
            int start = index;

            if (s.charAt(index) == '-') {
                index++;
            }

            while (index < s.length()
                    && Character.isDigit(s.charAt(index))) {
                index++;
            }

            int number = Integer.parseInt(s.substring(start, index));
            return new NestedInteger(number);
        }

        NestedInteger result = new NestedInteger();
        index++;

        while (index < s.length() && s.charAt(index) != ']') {
            if (s.charAt(index) == ',') {
                index++;
            } else {
                result.add(parse(s));
            }
        }

        index++;
        return result;
    }
}