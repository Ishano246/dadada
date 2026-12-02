import java.util.Random;
import java.util.Scanner;

public class Assignment07_QuickSortPivotStrategies {
    static long comparisons;
    static Random rand = new Random();

    enum Strategy { FIRST, LAST, RANDOM, MEDIAN_OF_THREE }

    static void sortWithStrategy(int[] arr, Strategy strategy) {
        comparisons = 0;
        quickSort(arr, 0, arr.length - 1, strategy);
    }

    static void quickSort(int[] arr, int low, int high, Strategy strategy) {
        if (low < high) {
            int pi = partition(arr, low, high, strategy);
            quickSort(arr, low, pi - 1, strategy);
            quickSort(arr, pi + 1, high, strategy);
        }
    }

    static int medianOfThree(int[] arr, int low, int high) {
        int mid = low + (high - low) / 2;
        if (arr[low] > arr[mid]) swap(arr, low, mid);
        if (arr[low] > arr[high]) swap(arr, low, high);
        if (arr[mid] > arr[high]) swap(arr, mid, high);
        return mid;
    }

    static int partition(int[] arr, int low, int high, Strategy strategy) {
        int pivotIndex = high;
        if (strategy == Strategy.FIRST) {
            pivotIndex = low;
        } else if (strategy == Strategy.RANDOM) {
            pivotIndex = low + rand.nextInt(high - low + 1);
        } else if (strategy == Strategy.MEDIAN_OF_THREE) {
            pivotIndex = medianOfThree(arr, low, high);
        }
        swap(arr, pivotIndex, high);

        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            comparisons++;
            if (arr[j] <= pivot) {
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }

    static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] base = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) base[i] = sc.nextInt();

        for (Strategy s : Strategy.values()) {
            int[] copy = base.clone();
            long t0 = System.nanoTime();
            sortWithStrategy(copy, s);
            long dt = System.nanoTime() - t0;
            System.out.printf("Strategy %-15s | Comparisons: %-6d | Time: %d ns%n", s, comparisons, dt);
        }
        sc.close();
    }
}