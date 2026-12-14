package practice.h016;

// https://leetcode.com/problems/flood-fill/
public class FloodFill {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int originalColor = image[sr][sc];

        if (originalColor == color) {
            return image;
        }

        fill(image, sr, sc, originalColor, color);

        return image;
    }

    private void fill(int[][] image, int row, int col,
                      int originalColor, int color) {
        if (row < 0 || row >= image.length ||
                col < 0 || col >= image[0].length ||
                image[row][col] != originalColor) {
            return;
        }

        image[row][col] = color;

        fill(image, row - 1, col, originalColor, color);
        fill(image, row + 1, col, originalColor, color);
        fill(image, row, col - 1, originalColor, color);
        fill(image, row, col + 1, originalColor, color);
    }
}
