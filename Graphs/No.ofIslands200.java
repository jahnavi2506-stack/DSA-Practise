Pattern Recognition
- Pattern: Graph Traversal → DFS/BFS on a 2D grid (connected components).
- Treat each '1' as land; explore its horizontal and vertical neighbors to find all connected land cells.
- Whenever you find an unvisited '1', increment the island count and explore the entire island.

Brute Force Approach
- Check every cell; whenever you find '1', count it as an island without properly exploring and marking its connected neighbors.
- Problem: This counts individual land cells, not connected islands, so it does not correctly solve the problem.
- Complexity: (O(mn)) time, (O(1)) extra space, but incorrect for this problem.

Optimal Approach — DFS
- Traverse every cell; when you encounter an unvisited '1', increment the count and run DFS to visit all connected land cells.
- During DFS, mark each visited land cell as '0' and recursively explore its four neighbors, preventing duplicate counting.
- Complexity: Time (O(mn)); auxiliary space (O(mn)) worst case due to the DFS recursion stack.


class Solution {
    public int numIslands(char[][] grid) {

        // Number of rows and columns in the grid
        int m = grid.length;
        int n = grid[0].length;

        // Stores the total number of islands
        int count = 0;

        // Visit every cell in the grid
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                // If this cell is land, we found a new island
                if (grid[i][j] == '1') {
                    count++;

                    // Explore the entire connected island
                    dfs(grid, i, j);
                }
            }
        }

        // Return the total number of islands
        return count;
    }

    // DFS explores all connected land cells from (i, j)
    private void dfs(char[][] grid, int i, int j) {

        // Stop if outside the grid or the cell is water
        if (i < 0 || i >= grid.length ||
            j < 0 || j >= grid[0].length ||
            grid[i][j] == '0') {
            return;
        }

        // Mark this land cell as visited
        // Changing '1' to '0' avoids visiting it again
        grid[i][j] = '0';

        // Explore the cell above
        dfs(grid, i - 1, j);

        // Explore the cell below
        dfs(grid, i + 1, j);

        // Explore the cell on the left
        dfs(grid, i, j - 1);

        // Explore the cell on the right
        dfs(grid, i, j + 1);
    }
}
