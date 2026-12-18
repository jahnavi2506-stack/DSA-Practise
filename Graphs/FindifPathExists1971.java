Pattern Recognition
- Keywords: Graph, vertices, edges, source, destination, valid path
- Pattern:Graph Traversal – DFS / BFS (Reachability)
- Goal: Check whether destination is reachable from source using an undirected graph.

Brute Force: For every reachable vertex, repeatedly scan the entire `edges` array to find its neighbours.
Use a visited array to avoid revisiting vertices.
Time: O(V × E) | Space: O(V)

Optimal Approach: Adjacency List + DFS: Build an adjacency list and add edges in both directions; maintain a visited array.
Use an iterative DFS with a stack to explore unvisited neighbours until destination is found.
Time: O(V + E) | Space: O(V + E)

**Key takeaway:** For graph reachability problems, remember **Adjacency List + Visited + DFS/BFS**.

class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {

        // Step 1: Create an adjacency list
        List<List<Integer>> adj = new ArrayList<>();

        // Step 2: Initialize an empty neighbour list for every vertex
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Step 3: Build the undirected graph
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            // Add edges in both directions
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        // Step 4: Create visited array
        boolean[] visited = new boolean[n];

        // Step 5: Initialize DFS using a stack
        Stack<Integer> stack = new Stack<>();

        // Start traversal from source
        stack.push(source);
        visited[source] = true;

        // Step 6: Traverse while stack is not empty
        while (!stack.isEmpty()) {

            // Remove the top vertex from stack
            int node = stack.pop();

            // Check if destination is reached
            if (node == destination) {
                return true;
            }

            // Step 7: Explore all neighbours
            for (int neighbour : adj.get(node)) {

                // Visit only unvisited neighbours
                if (!visited[neighbour]) {

                    // Mark visited before pushing
                    visited[neighbour] = true;

                    // Add neighbour to stack
                    stack.push(neighbour);
                }
            }
        }

        // Step 8: Destination is unreachable
        return false;
    }
}
