import java.util.Scanner;

public class Assignment14_KnapsackMultiCapacity {
    static int solveKnapsack(int[] wt, int[] val, int cap) {
        int[] dp = new int[cap + 1];
        for (int i = 0; i < wt.length; i++) {
            for (int w = cap; w >= wt[i]; w--) {
                dp[w] = Math.max(dp[w], val[i] + dp[w - wt[i]]);
            }
        }
        return dp[cap];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of test cases: ");
        int T = sc.nextInt();

        for (int tc = 1; tc <= T; tc++) {
            System.out.println("\n--- Test Case " + tc + " ---");
            System.out.print("Enter number of items: ");
            int n = sc.nextInt();
            int[] wt = new int[n];
            int[] val = new int[n];

            System.out.println("Enter weights:");
            for (int i = 0; i < n; i++) wt[i] = sc.nextInt();

            System.out.println("Enter values:");
            for (int i = 0; i < n; i++) val[i] = sc.nextInt();

            System.out.print("Enter number of capacities to compare: ");
            int k = sc.nextInt();
            System.out.println("Enter capacities:");
            for (int c = 0; c < k; c++) {
                int cap = sc.nextInt();
                System.out.println("Capacity " + cap + " -> Max Profit: " + solveKnapsack(wt, val, cap));
            }
        }
        sc.close();
    }
}