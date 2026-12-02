import java.util.Scanner;

public class Assignment03_Factorial {
    static long factorialIterative(int n) {
        long res = 1;
        for (int i = 2; i <= n; i++) res *= i;
        return res;
    }

    static long factorialRecursive(int n) {
        if (n <= 1) return 1;
        return n * factorialRecursive(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative integer (0-20 for long): ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
        } else {
            System.out.println("Iterative Factorial: " + factorialIterative(n));
            System.out.println("Recursive Factorial: " + factorialRecursive(n));
            System.out.println("Time Complexity: O(n) for both.");
            System.out.println("Space Complexity: O(1) iterative vs O(n) call stack for recursive.");
        }
        sc.close();
    }
}