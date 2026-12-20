 Pattern Recognition: Dynamic Programming (1D DP) – Fibonacci sequence.
Identification: To reach step `n`, we can come from either step `n-1` (1 step) or `n-2` (2 steps).
Recurrence Relation:`dp[n] = dp[n-1] + dp[n-2]`
 Time: O(n), Space: O(n) for DP array; optimized to O(1).

Brute Force – Recursion: At every step, explore two choices: climb 1 step or climb 2 steps.
Logic:`climbStairs(n) = climbStairs(n-1) + climbStairs(n-2)`.
Base Cases: Return `1` when `n == 0` (one valid way) and `0` when `n < 0` (invalid path).
Time: O(2ⁿ), Space: O(n) recursion stack.

Optimal Solution – Dynamic Programming (Space Optimized)
Maintain only the previous two results instead of storing the entire DP array.
Initialization:`prev2 = 1` (ways to reach step 0), `prev1 = 1` (ways to reach step 1).
Logic: Calculate `current = prev1 + prev2`, then update `prev2 = prev1` and `prev1 = current`.
Return: Return `prev1` because it stores the latest DP result and is initialized to 1 for `n = 1`, even when the loop doesn't execute.
Why not return `current`? `current` is declared inside the loop, so it is not accessible outside the loop. Also, the loop doesn't execute when `n = 1`, so `current` is never initialized.
Time: O(n), Space: O(1).

class Solution {
    public int climbStairs(int n) {

        // Stores the number of ways to reach step 0
        int prev2 = 1;

        // Stores the number of ways to reach step 1
        int prev1 = 1;

        // Start calculating from step 2
        for (int i = 2; i <= n; i++) {

            // Current ways = ways from previous step + ways from two steps before
            int current = prev1 + prev2;

            // Shift previous values for the next iteration
            prev2 = prev1;
            prev1 = current;
        }

        // Return the latest calculated answer
        return prev1;
    }
}
