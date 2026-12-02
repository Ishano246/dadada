import java.util.Scanner;

public class Assignment22_NQueens {
    static int solutionCount = 0;

    static boolean isSafe(int[] queens, int row, int col) {
        for (int prevRow = 0; prevRow < row; prevRow++) {
            int prevCol = queens[prevRow];
            if (prevCol == col || Math.abs(prevCol - col) == Math.abs(prevRow - row)) {
                return false;
            }
        }
        return true;
    }

    static void solve(int row, int n, int[] queens) {
        if (row == n) {
            solutionCount++;
            System.out.println("Solution " + solutionCount + ":");
            for (int r = 0; r < n; r++) {
                for (int c = 0; c < n; c++) {
                    System.out.print(queens[r] == c ? "Q " : ". ");
                }
                System.out.println();
            }
            System.out.println();
            return;
        }

        for (int col = 0; col < n; col++) {
            if (isSafe(queens, row, col)) {
                queens[row] = col;
                solve(row + 1, n, queens);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N (board size N x N): ");
        int n = sc.nextInt();

        solve(0, n, new int[n]);
        System.out.println("Total solutions for N = " + n + ": " + solutionCount);
        System.out.println("Worst-case Time Complexity: O(N!) | Space Complexity: O(N)");
        sc.close();
    }
}