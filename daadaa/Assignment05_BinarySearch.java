public import java.util.Arrays;
import java.util.Scanner;

public class Assignment05_BinarySearch {
    static int binarySearchIterative(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == target) return mid;
            else if (arr[mid] < target) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    static int binarySearchRecursive(int[] arr, int low, int high, int target) {
        if (low > high) return -1;
        int mid = low + (high - low) / 2;
        if (arr[mid] == target) return mid;
        if (arr[mid] < target) return binarySearchRecursive(arr, mid + 1, high, target);
        return binarySearchRecursive(arr, low, mid - 1, target);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter elements (will be sorted for binary search):");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        Arrays.sort(arr);

        System.out.print("Sorted array: ");
        for (int x : arr) System.out.print(x + " ");

        System.out.print("\nEnter target element to search: ");
        int target = sc.nextInt();

        int idxIter = binarySearchIterative(arr, target);
        int idxRec = binarySearchRecursive(arr, 0, n - 1, target);

        System.out.println("Iterative index: " + idxIter + " (Space: O(1))");
        System.out.println("Recursive index: " + idxRec + " (Space: O(log n))");
        System.out.println("Time Complexity: O(log n) for both.");
        sc.close();
    }
} {
    
}
