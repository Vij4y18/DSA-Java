package DP_1D_array;

import java.util.Arrays;

// problem-link: https://leetcode.com/problems/climbing-stairs/
public class ClimbingStairs {
    static int climbStairsMemoizations (int n, int[] dp) {
        if (n < 0) return 0;

        if (n == 0) return 1;

        if (dp[n] != -1) return dp[n];

        return dp[n] = climbStairsMemoizations(n-1,dp) + climbStairsMemoizations(n-2, dp);
    }

    // Tabulation
    static int tabulation (int n) {
        int[] dp = new int[n+1];

        dp[1] = 1;
        dp[2] = 2;

        for (int i=3; i<=n; i++) {
            dp[i] = dp[i-1] + dp[i-2];
        }

        return dp[n];
    }

    public static void main(String[] args) {
        int n = 3;
        int[] dp = new int[n+1];
        Arrays.fill(dp, -1);


        System.out.print("Climb Stair using DP memoization: ");
        System.out.println(climbStairsMemoizations(n,dp));
    }
}
