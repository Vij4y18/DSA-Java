package DP_1D_array;

public class Fibonacci {

    static int fib (int n) {
        if (n <= 1) return n;

        return fib(n-1) + fib(n-2);
    }

    static int fibUsingMemoization (int n, int[] arr) {
        if (n <= 1) return n;

        if (arr[n] != 0) {
            return arr[n];
        }

        return arr[n] = fibUsingMemoization(n-1, arr) + fibUsingMemoization(n-2,arr);
    }

    static int fibUsingTabulation(int n) {

        int[] dp = new int[n + 1];

        dp[0] = 0;
        dp[1] = 1;

        for (int i = 2; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }

        return dp[n];
    }

    public static void main(String[] args) {
        int n = 4;
        int[] arr = new int[n+1];

        System.out.print("Fibonacci using Recursion: ");
        System.out.println(fib(n));

        System.out.print("Fibonacci using Memoization: ");
        System.out.println(fibUsingMemoization(n,arr));

        System.out.print("Fibonacci using Tabulation: ");
        System.out.println(fibUsingTabulation(n));
    }
}
