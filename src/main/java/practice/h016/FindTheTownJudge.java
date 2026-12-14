package practice.h016;

// https://leetcode.com/problems/find-the-town-judge/
public class FindTheTownJudge {
    public int findJudge(int n, int[][] trust) {
        int[] score = new int[n + 1];

        for (int[] relation : trust) {
            score[relation[0]]--;
            score[relation[1]]++;
        }

        for (int i = 1; i <= n; i++) {
            if (score[i] == n - 1) {
                return i;
            }
        }

        return -1;
    }
}
