
package practice.h02;

// advanced
// https://leetcode.com/problems/a-number-after-a-double-reversal/
public class ANumberAfterADoubleReversal {

    public boolean isSameAfterReversals(int num) {
        return num == 0 || num % 10 != 0;
    }
}