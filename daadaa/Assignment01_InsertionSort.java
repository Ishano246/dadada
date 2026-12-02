import java.util.Scanner;

public class Assignment01_InsertionSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        long comparisons = 0, shifts = 0;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;

            while (j >= 0) {
                comparisons++;
                if (arr[j] > key) {
                    arr[j + 1] = arr[j];
                    shifts++;
                    j--;
                } else {
                    break;
                }
            }
            arr[j + 1] = key;
        }

        System.out.print("Sorted array: ");
        for (int x : arr) System.out.print(x + " ");
        System.out.println("\nTotal Comparisons: " + comparisons);
        System.out.println("Total Shifts: " + shifts);
        sc.close();
    }
}