import java.util.Scanner;

public class Assignment11_KthSmallest {
    static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low;
        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
            }
        }
        int temp = arr[i];
        arr[i] = arr[high];
        arr[high] = temp;
        return i;
    }

    static int quickSelect(int[] arr, int low, int high, int kIndex) {
        if (low == high) return arr[low];
        int pi = partition(arr, low, high);
        if (pi == kIndex) return arr[pi];
        else if (kIndex < pi) return quickSelect(arr, low, pi - 1, kIndex);
        else return quickSelect(arr, pi + 1, high, kIndex);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        System.out.print("Enter k (1 to " + n + "): ");
        int k = sc.nextInt();

        if (k < 1 || k > n) {
            System.out.println("Invalid k.");
        } else {
            int ans = quickSelect(arr, 0, n - 1, k - 1);
            System.out.println(k + "-th smallest element: " + ans);
            System.out.println("Average Time: O(n) | Worst Case: O(n^2) | Space: O(log n) avg.");
        }
        sc.close();
    }
}