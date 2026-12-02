import java.util.Arrays;
import java.util.Scanner;

public class Assignment24_CoinChangeGreedy {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of coin denominations: ");
        int n = sc.nextInt();
        int[] coins = new int[n];

        System.out.println("Enter coin denominations:");
        for (int i = 0; i < n; i++) coins[i] = sc.nextInt();

        System.out.print("Enter target amount: ");
        int amount = sc.nextInt();

        Arrays.sort(coins);
        int count = 0, rem = amount;
        System.out.print("Coins used (Greedy): ");
        for (int i = n - 1; i >= 0 && rem > 0; i--) {
            if (coins[i] <= rem) {
                int take = rem / coins[i];
                rem -= take * coins[i];
                count += take;
                for (int k = 0; k < take; k++) System.out.print(coins[i] + " ");
            }
        }

        if (rem == 0) {
            System.out.println("\nMinimum coins (Greedy): " + count);
        } else {
            System.out.println("\nExact amount could not be formed with greedy step (remaining: " + rem + ")");
        }
        System.out.println("Note: Greedy works optimally for canonical coin systems (e.g., standard currency), but DP is needed for arbitrary denominations.");
        sc.close();
    }
}