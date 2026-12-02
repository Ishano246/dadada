import java.util.Scanner;

public class Assignment02_BubbleSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        long startTime = System.nanoTime();
        long swaps = 0;

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swaps++;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }

        long elapsedNs = System.nanoTime() - startTime;
        System.out.print("Sorted array: ");
        for (int x : arr) System.out.print(x + " ");
        System.out.println("\nSwaps: " + swaps + " | Time taken: " + elapsedNs + " ns");
        sc.close();
    }
}