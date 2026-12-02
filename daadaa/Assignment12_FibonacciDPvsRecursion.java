import java.util.Scanner;

public class Assignment12_FibonacciDPvsRecursion {
    static long fibRecursive(int n) {
        if (n <= 1) return n;
        return fibRecursive(n - 1) + fibRecursive(n - 2);
    }

    static long fibDP(int n) {
        if (n <= 1) return n;
        long prev2 = 0, prev1 = 1;
        for (int i = 2; i <= n; i++) {
            long curr = prev1 + prev2;
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n (0-40 recommended for naive recursion): ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Enter a non-negative integer.");
        } else {
            long t1 = System.nanoTime();
            long rAns = (n <= 42) ? fibRecursive(n) : -1;
            long d1 = System.nanoTime() - t1;

            long t2 = System.nanoTime();
            long dpAns = fibDP(n);
            long d2 = System.nanoTime() - t2;

            if (rAns != -1) {
                System.out.println("Naive Recursion -> Fib(" + n + ") = " + rAns + " | Time: " + d1 + " ns | Time: O(2^n), Space: O(n)");
            } else {
                System.out.println("Naive Recursion skipped for large n to avoid exponential delay.");
            }
            System.out.println("Bottom-Up DP     -> Fib(" + n + ") = " + dpAns + " | Time: " + d2 + " ns | Time: O(n), Space: O(1)");
        }
        sc.close();
    }
}