import java.util.Scanner;

public class Assignment10_MinMaxDivideAndConquer {
    static class Pair {
        int min, max;
        Pair(int min, int max) { this.min = min; this.max = max; }
    }

    static long comparisons = 0;

    static Pair findMinMax(int[] arr, int low, int high) {
        if (low == high) {
            return new Pair(arr[low], arr[low]);
        }
        if (high == low + 1) {
            comparisons++;
            if (arr[low] < arr[high]) return new Pair(arr[low], arr[high]);
            else return new Pair(arr[high], arr[low]);
        }

        int mid = low + (high - low) / 2;
        Pair left = findMinMax(arr, low, mid);
        Pair right = findMinMax(arr, mid + 1, high);

        comparisons++;
        int overallMin = left.min < right.min ? left.min : right.min;
        comparisons++;
        int overallMax = left.max > right.max ? left.max : right.max;

        return new Pair(overallMin, overallMax);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        Pair res = findMinMax(arr, 0, n - 1);
        System.out.println("Minimum: " + res.min);
        System.out.println("Maximum: " + res.max);
        System.out.println("Comparisons made: " + comparisons + " (Theoretical for power of 2: 3n/2 - 2)");
        sc.close();
    }
}