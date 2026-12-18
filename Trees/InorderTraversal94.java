Pattern Recognition: DFS + recursion 

Brute Force: Traverse the tree and collect all node values.
Then arrange/process the nodes according to Left → Root → Right.
This adds unnecessary work because traversal itself can produce the answer in order.
Time: O(n log n) if sorting is used, Space: O(n)

Optimal: Use a stack to push nodes while moving left; when curr == null, pop a node, add its value to the result, 
and move to its right child.
Repeat while curr != null || !stack.isEmpty() to visit nodes in Left → Root → Right order.
Time: O(n), Space: O(h) — recursion stack / explicit stack.

class Solution {

    public List<Integer> inorderTraversal(TreeNode root) {

        // Create a list to store the inorder traversal
        List<Integer> result = new ArrayList<>();

        // Call the recursive helper function
        // It will add nodes in: LEFT → ROOT → RIGHT order
        inorder(root, result);

        // Return the final inorder traversal
        return result;
    }

    // Helper function for recursive inorder traversal
    private void inorder(TreeNode root, List<Integer> result) {

        // Base case:
        // If there is no node, stop the recursion
        if (root == null) {
            return;
        }

        // 1. Visit LEFT subtree
        inorder(root.left, result);

        // 2. Process the current ROOT node
        result.add(root.val);

        // 3. Visit RIGHT subtree
        inorder(root.right, result);
    }
}


class Solution {
    public List<Integer> inorderTraversal(TreeNode root) {

        // 1. Stores node values in inorder: Left -> Node -> Right
        List<Integer> result = new ArrayList<>();

        // 2. Stack stores nodes so we can return to their parents
        Deque<TreeNode> stack = new ArrayDeque<>();

        // 3. Start traversal from the root
        TreeNode curr = root;

        // Continue while there is a current node or a saved node
        // !stack.isEmpty() means the stack is NOT empty
        while (curr != null || !stack.isEmpty()) {

            // 4. Go as far left as possible
            while (curr != null) {

                // Save the current node for later
                stack.push(curr);

                // Move to the left child
                curr = curr.left;
            }

            // 5. No more left nodes: retrieve the last saved node
            curr = stack.pop();

            // 6. Visit the node by adding its value to the result
            result.add(curr.val);

            // 7. Explore the right subtree
            curr = curr.right;
        }

        // 8. Return the completed inorder traversal
        return result;
    }
}
