import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Assignment13_Knapsack01Items {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of items: ");
        int n = sc.nextInt();
        int[] wt = new int[n];
        int[] val = new int[n];

        System.out.println("Enter weights of items:");
        for (int i = 0; i < n; i++) wt[i] = sc.nextInt();

        System.out.println("Enter values/profits of items:");
        for (int i = 0; i < n; i++) val[i] = sc.nextInt();

        System.out.print("Enter knapsack capacity W: ");
        int W = sc.nextInt();

        int[][] dp = new int[n + 1][W + 1];
        for (int i = 1; i <= n; i++) {
            for (int w = 0; w <= W; w++) {
                dp[i][w] = dp[i - 1][w];
                if (wt[i - 1] <= w) {
                    dp[i][w] = Math.max(dp[i][w], val[i - 1] + dp[i - 1][w - wt[i - 1]]);
                }
            }
        }

        List<Integer> selected = new ArrayList<>();
        int remW = W;
        for (int i = n; i >= 1; i--) {
            if (dp[i][remW] != dp[i - 1][remW]) {
                selected.add(i);
                remW -= wt[i - 1];
            }
        }
        Collections.reverse(selected);

        System.out.println("Maximum Profit: " + dp[n][W]);
        System.out.println("Selected item indices (1-based): " + selected);
        System.out.println("Time Complexity: O(n * W) | Space Complexity: O(n * W)");
        sc.close();
    }
}