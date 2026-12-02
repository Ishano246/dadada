import java.util.Scanner;

public class Assignment27_RodCuttingDP {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rod length n: ");
        int n = sc.nextInt();
        int[] price = new int[n];

        System.out.println("Enter prices for piece lengths 1 to " + n + ":");
        for (int i = 0; i < n; i++) price[i] = sc.nextInt();

        int[] dp = new int[n + 1];
        for (int len = 1; len <= n; len++) {
            int maxVal = Integer.MIN_VALUE;
            for (int cut = 1; cut <= len; cut++) {
                maxVal = Math.max(maxVal, price[cut - 1] + dp[len - cut]);
            }
            dp[len] = maxVal;
        }

        System.out.println("Maximum Revenue for rod of length " + n + ": " + dp[n]);
        System.out.println("Time Complexity: O(n^2) | Space Complexity: O(n)");
        sc.close();
    }
}