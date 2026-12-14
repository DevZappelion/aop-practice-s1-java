package practice.h010;

// https://leetcode.com/problems/find-the-k-th-character-in-string-game-i/
public class FindTheKthCharacterInStringGameI {
    public char kthCharacter(int k) {
        int operations = Integer.bitCount(k -\ 1);
        return (char) ('a' + operations);
    }
}
