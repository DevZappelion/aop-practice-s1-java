package homework.h06;

// advanced
// https://leetcode.com/problems/string-to-integer-atoi/
public class StringToIntegerAtoi {

    public int myAtoi(String s) {
        int i = 0;
        int sign = 1;
        int result = 0;

        while (i < s.length() && s.charAt(i) == ' ') {
            i++;
        }

        if (i < s.length() && (s.charAt(i) == '+' || s.charAt(i) == '-')) {
            if (s.charAt(i) == '-') {
                sign = -1;
            }
            i++;
        }

        int limit = sign == 1 ? -Integer.MAX_VALUE : Integer.MIN_VALUE;
        int multMin = limit / 10;

        while (i < s.length() && Character.isDigit(s.charAt(i))) {
            int digit = s.charAt(i) - '0';

            if (result < multMin) {
                return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }

            result *= 10;

            if (result < limit + digit) {
                return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }

            result -= digit;
            i++;
        }

        return sign == 1 ? -result : result;
    }
}
