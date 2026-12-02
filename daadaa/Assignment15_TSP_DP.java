import java.util.Arrays;
import java.util.Scanner;

public class Assignment15_TSP_DP {
    static final int INF = 1_000_000_000;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of cities (n <= 15 recommended): ");
        int n = sc.nextInt();
        int[][] dist = new int[n][n];

        System.out.println("Enter distance matrix (" + n + "x" + n + "):");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                dist[i][j] = sc.nextInt();
            }
        }

        int fullMask = (1 << n) - 1;
        int[][] dp = new int[1 << n][n];
        for (int[] row : dp) Arrays.fill(row, INF);
        dp[1][0] = 0; // Start at city 0

        for (int mask = 1; mask <= fullMask; mask++) {
            for (int u = 0; u < n; u++) {
                if ((mask & (1 << u)) == 0 || dp[mask][u] == INF) continue;
                for (int v = 0; v < n; v++) {
                    if ((mask & (1 << v)) == 0) {
                        int nextMask = mask | (1 << v);
                        dp[nextMask][v] = Math.min(dp[nextMask][v], dp[mask][u] + dist[u][v]);
                    }
                }
            }
        }

        int minCost = INF;
        for (int u = 1; u < n; u++) {
            if (dp[fullMask][u] != INF) {
                minCost = Math.min(minCost, dp[fullMask][u] + dist[u][0]);
            }
        }

        System.out.println("Minimum TSP Tour Cost: " + minCost);
        System.out.println("Time Complexity: O(n^2 * 2^n) | Space Complexity: O(n * 2^n)");
        sc.close();
    }
}