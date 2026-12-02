import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Assignment09_MajorityElement {
    static int majorityCounting(int[] arr) {
        Map<Integer, Integer> freq = new HashMap<>();
        int majCount = arr.length / 2;
        for (int x : arr) {
            int c = freq.getOrDefault(x, 0) + 1;
            freq.put(x, c);
            if (c > majCount) return x;
        }
        return -1;
    }

    static int countInRange(int[] arr, int num, int lo, int hi) {
        int count = 0;
        for (int i = lo; i <= hi; i++) {
            if (arr[i] == num) count++;
        }
        return count;
    }

    static int majorityDivideAndConquer(int[] arr, int lo, int hi) {
        if (lo == hi) return arr[lo];
        int mid = lo + (hi - lo) / 2;
        int left = majorityDivideAndConquer(arr, lo, mid);
        int right = majorityDivideAndConquer(arr, mid + 1, hi);

        if (left == right) return left;

        int leftCount = countInRange(arr, left, lo, hi);
        int rightCount = countInRange(arr, right, lo, hi);
        return leftCount > rightCount ? left : right;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        int candDC = majorityDivideAndConquer(arr, 0, n - 1);
        int actualCountDC = countInRange(arr, candDC, 0, n - 1);
        int ansDC = actualCountDC > n / 2 ? candDC : -1;
        int ansCount = majorityCounting(arr);

        System.out.println("Divide & Conquer result (> n/2): " + ansDC);
        System.out.println("HashMap Counting result (> n/2): " + ansCount);
        System.out.println("D&C Time: O(n log n), Space: O(log n) | Counting Time: O(n), Space: O(n).");
        sc.close();
    }
}