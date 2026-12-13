package practice.h01;

// base
// https://leetcode.com/problems/smallest-even-multiple/
public class SmallestEvenMultiple {

    public int smallestEvenMultiple(int n) {
        if (n % 2 == 0) {
            return n;
        } else {
            return n * 2;
        }
    }
}