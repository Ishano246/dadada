import java.util.Arrays;
import java.util.Scanner;

public class Assignment16_TSP_DPvsBruteForce {
    static final int INF = 1_000_000_000;
    static int bestBrute = INF;

    static void bruteForce(int[][] dist, boolean[] visited, int curr, int count, int cost, int n) {
        if (count == n) {
            bestBrute = Math.min(bestBrute, cost + dist[curr][0]);
            return;
        }
        for (int next = 1; next < n; next++) {
            if (!visited[next]) {
                visited[next] = true;
                bruteForce(dist, visited, next, count + 1, cost + dist[curr][next], n);
                visited[next] = false;
            }
        }
    }

    static int tspDP(int[][] dist, int n) {
        int fullMask = (1 << n) - 1;
        int[][] dp = new int[1 << n][n];
        for (int[] row : dp) Arrays.fill(row, INF);
        dp[1][0] = 0;

        for (int mask = 1; mask <= fullMask; mask++) {
            for (int u = 0; u < n; u++) {
                if ((mask & (1 << u)) == 0 || dp[mask][u] == INF) continue;
                for (int v = 0; v < n; v++) {
                    if ((mask & (1 << v)) == 0) {
                        int nm = mask | (1 << v);
                        dp[nm][v] = Math.min(dp[nm][v], dp[mask][u] + dist[u][v]);
                    }
                }
            }
        }
        int ans = INF;
        for (int u = 1; u < n; u++) {
            if (dp[fullMask][u] != INF) ans = Math.min(ans, dp[fullMask][u] + dist[u][0]);
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of cities (n <= 10 recommended for brute-force): ");
        int n = sc.nextInt();
        int[][] dist = new int[n][n];

        System.out.println("Enter distance matrix:");
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) dist[i][j] = sc.nextInt();

        bestBrute = INF;
        boolean[] visited = new boolean[n];
        visited[0] = true;
        long t1 = System.nanoTime();
        bruteForce(dist, visited, 0, 1, 0, n);
        long d1 = System.nanoTime() - t1;

        long t2 = System.nanoTime();
        int dpCost = tspDP(dist, n);
        long d2 = System.nanoTime() - t2;

        System.out.println("Brute-Force Min Cost: " + bestBrute + " | Time: " + d1 + " ns | Complexity: O((n-1)!)");
        System.out.println("DP Min Cost         : " + dpCost + " | Time: " + d2 + " ns | Complexity: O(n^2 * 2^n)");
        sc.close();
    }
}