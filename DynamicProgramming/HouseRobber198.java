Pattern Recognition: Dynamic Programming (1D DP) – Take or Skip pattern.
At every house, we have two choices: rob the current house or skip it. We cannot rob two adjacent houses.

Brute Force – Recursion: At every house, explore two choices: rob it or skip it.
Logic: rob(i) = Math.max(rob(i-1), nums[i] + rob(i-2)) when calculating from the beginning, with appropriate base cases.
Base Cases: Return 0 when the index goes beyond the last house. For an empty range, no money can be robbed.
Complexity: Time: O(2ⁿ), Space: O(n) recursion stack.

Optimal Solution – Dynamic Programming (Space Optimized)
Maintain only the maximum money calculated for the previous two houses instead of storing the entire DP array.
Maximum money calculated up to the latest house. It is also initialized before the loop, so it works when there is only one house.
Complexity: Time: O(n), Space: O(1).

class Solution {
    public int rob(int[] nums) {

        int n = nums.length;

        // Handle the case where there is only one house
        if (n == 1) {
            return nums[0];
        }

        // Maximum money that can be robbed up to house 0
        int prev2 = nums[0];

        // Maximum money that can be robbed up to house 1
        int prev1 = Math.max(nums[0], nums[1]);

        // Start calculating from the third house (index 2)
        for (int i = 2; i < n; i++) {

            // Choice 1: Skip current house -> prev1
            // Choice 2: Rob current house -> prev2 + nums[i]
            int current = Math.max(prev1, prev2 + nums[i]);

            // Update previous two values for the next iteration
            prev2 = prev1;
            prev1 = current;
        }

        // Return prev1 because it stores the maximum money
        // robbed up to the last house
        return prev1;
    }
}

5. Understanding the Return Statement

Why return prev1 instead of prev2 or current?
prev1 stores the maximum money up to the latest processed house.
prev2 stores the result from two positions behind the next house being processed.
current is declared inside the loop, so it cannot be accessed outside the loop. Also, the loop might not execute.
prev1 is initialized before the loop and always holds the final answer.
Therefore, use return prev1.

6. Understanding the Correct Condition
Correct condition:current = Math.max(prev1, prev2 + nums[i]);
prev1 → Skip current house; retain the maximum money calculated up to the previous house.
prev2 + nums[i] → Rob current house; add its money to the maximum amount from two houses before.

Mistake in my original code: current = Math.max(prev2, prev1 + nums[i]);
Why was it wrong?
prev2 alone does not represent the maximum money when skipping the current house.
prev1 + nums[i] can include the previous adjacent house and current house together, violating the restriction.
Remember: The argument order in Math.max() does not matter. The expressions representing the two choices must be correct.