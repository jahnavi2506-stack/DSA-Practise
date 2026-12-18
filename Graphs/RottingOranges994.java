Pattern Recognition: Multiple starting points (initial rotten oranges).
 Minimum time - Multi-Source BFS

Brute Force: Every minute, scan the entire grid and identify fresh oranges adjacent to rotten oranges.
Mark those oranges rotten simultaneously and repeat until no more changes occur.
Time:O((m × n)²)  Space:O(m × n) for temporary updates.

Optimal Approach: Add all initially rotten oranges to a queue and count fresh oranges.
Process the queue level by level; rot adjacent fresh oranges and increment minutes after each level that causes rotting.
If fresh oranges remain, return -1; otherwise return minutes.
Time: O(m × n), Space: O(m × n) 


class Solution {
    public int orangesRotting(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        Queue<int[]> queue = new ArrayDeque<>();
        int fresh = 0;

        // Step 1: Add all rotten oranges and count fresh oranges
        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {

                if(grid[i][j] == 2) {
                    queue.offer(new int[]{i, j});
                }
                else if(grid[i][j] == 1) {
                    fresh++;
                }
            }
        }

        // Step 2: No fresh oranges
        if(fresh == 0) return 0;

        int minutes = 0;

        // Four directions: up, down, left, right
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        // Step 3: Multi-Source BFS
        while(!queue.isEmpty()) {

            int size = queue.size();
            boolean rotted = false;

            for(int i = 0; i < size; i++) {

                int[] curr = queue.poll();

                int row = curr[0];
                int col = curr[1];

                // Explore four neighbours
                for(int d = 0; d < 4; d++) {

                    int newRow = row + dr[d];
                    int newCol = col + dc[d];

                    // Check boundaries and fresh orange
                    if(newRow >= 0 && newRow < m &&
                       newCol >= 0 && newCol < n &&
                       grid[newRow][newCol] == 1) {

                        // Make fresh orange rotten
                        grid[newRow][newCol] = 2;

                        fresh--;
                        rotted = true;

                        queue.offer(new int[]{newRow, newCol});
                    }
                }
            }

            // Increment time after one complete level
            if(rotted) {
                minutes++;
            }
        }

        // Step 4: Check whether all oranges rotted
        return fresh == 0 ? minutes : -1;
    }
}
