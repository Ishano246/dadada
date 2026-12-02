import java.util.Arrays;
import java.util.Scanner;

public class Assignment17_FractionalKnapsack {
    static class Item {
        int wt, val;
        Item(int wt, int val) { this.wt = wt; this.val = val; }
        double ratio() { return (double) val / wt; }
    }

    static double fractionalKnapsack(Item[] items, int W) {
        Arrays.sort(items, (a, b) -> Double.compare(b.ratio(), a.ratio()));
        double totalVal = 0.0;
        int rem = W;

        for (Item it : items) {
            if (rem == 0) break;
            if (it.wt <= rem) {
                totalVal += it.val;
                rem -= it.wt;
            } else {
                totalVal += it.ratio() * rem;
                rem = 0;
            }
        }
        return totalVal;
    }

    static int zeroOneKnapsack(Item[] items, int W) {
        int[] dp = new int[W + 1];
        for (Item it : items) {
            for (int w = W; w >= it.wt; w--) {
                dp[w] = Math.max(dp[w], it.val + dp[w - it.wt]);
            }
        }
        return dp[W];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of items: ");
        int n = sc.nextInt();
        Item[] items = new Item[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Item " + (i + 1) + " weight and value: ");
            items[i] = new Item(sc.nextInt(), sc.nextInt());
        }

        System.out.print("Enter knapsack capacity W: ");
        int W = sc.nextInt();

        System.out.printf("Fractional Knapsack Max Value (Greedy, O(n log n)): %.2f%n", fractionalKnapsack(items, W));
        System.out.println("0/1 Knapsack Max Value (DP, O(n * W))          : " + zeroOneKnapsack(items, W));
        sc.close();
    }
}