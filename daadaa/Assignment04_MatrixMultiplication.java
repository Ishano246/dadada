import java.util.Scanner;

public class Assignment04_MatrixMultiplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows and columns of Matrix A (r1 c1): ");
        int r1 = sc.nextInt(), c1 = sc.nextInt();
        System.out.print("Enter rows and columns of Matrix B (r2 c2): ");
        int r2 = sc.nextInt(), c2 = sc.nextInt();

        if (c1 != r2) {
            System.out.println("Cannot multiply: c1 must equal r2.");
            sc.close();
            return;
        }

        int[][] A = new int[r1][c1];
        int[][] B = new int[r2][c2];
        int[][] C = new int[r1][c2];

        System.out.println("Enter elements of Matrix A:");
        for (int i = 0; i < r1; i++)
            for (int j = 0; j < c1; j++) A[i][j] = sc.nextInt();

        System.out.println("Enter elements of Matrix B:");
        for (int i = 0; i < r2; i++)
            for (int j = 0; j < c2; j++) B[i][j] = sc.nextInt();

        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c2; j++) {
                int sum = 0;
                for (int k = 0; k < c1; k++) {
                    sum += A[i][k] * B[k][j];
                }
                C[i][j] = sum;
            }
        }

        System.out.println("Resultant Matrix C:");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c2; j++) System.out.print(C[i][j] + " ");
            System.out.println();
        }
        System.out.println("Time Complexity: O(r1 * c1 * c2) [O(n^3) for n x n] | Auxiliary Space: O(r1 * c2) [O(n^2)].");
        sc.close();
    }
}