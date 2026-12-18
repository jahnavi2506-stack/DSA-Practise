Pattern Recognition: Graph Traversal
- You are given a grid, and each cell can be treated as a graph node.
- You need to visit all reachable neighboring cells that satisfy a condition: their value matches the starting pixel's original color.
- This is a DFS/BFS connected-component problem on a grid

Brute-force approach
Check every cell in the grid and compare its value with the starting pixel's original color.
Change every matching cell to the new color.
Problem: This changes even disconnected regions, so it does not correctly solve flood fill in general.
Time: (O(mn)), Auxiliary space: (O(1)), excluding the output image.

Optimal approach — DFS (Depth-First Search)
Save the starting pixel's original color; if it already equals the new color, return the image immediately.
From the starting pixel, change matching cells to the new color and recursively explore their four neighbors, stopping at boundaries or non-matching cells.
Each cell is processed at most once, so we visit only the connected region that needs updating.
Time: (O(mn)) worst case, because every cell may be visited.,Auxiliary space: (O(mn)) worst case due to the recursive call stack.


class Solution {

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {

        // Store the original color of the starting pixel
        int originalColor = image[sr][sc];

        // If both colors are the same, no changes are needed
        if (originalColor == color) {
            return image;
        }

        // Start DFS from the given starting pixel
        dfs(image, sr, sc, originalColor, color);

        return image;
    }

    private void dfs(int[][] image, int row, int col,
                     int originalColor, int color) {

        // Get the number of rows and columns
        int m = image.length;
        int n = image[0].length;

        // Base case 1: Check if the cell is outside the grid
        if (row < 0 || row >= m || col < 0 || col >= n) {
            return;
        }

        // Base case 2: Stop if the cell does not have the original color
        if (image[row][col] != originalColor) {
            return;
        }

        // Change the current pixel's color
        // This also prevents revisiting this cell
        image[row][col] = color;

        // Explore the four adjacent directions

        // Up
        dfs(image, row - 1, col, originalColor, color);

        // Down
        dfs(image, row + 1, col, originalColor, color);

        // Left
        dfs(image, row, col - 1, originalColor, color);

        // Right
        dfs(image, row, col + 1, originalColor, color);
    }
}
