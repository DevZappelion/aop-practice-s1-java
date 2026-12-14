
package practice.h02;

// base
// https://leetcode.com/problems/add-digits/
public class AddDigits {

    public int addDigits(int num) {
        if (num == 0) {
            return 0;
        }
        return 1 + (num - 1) % 9;
    }
}
