import java.util.Scanner;

public class Assignment23_GraphColoring4Nodes {
    static final int N = 4;

    static boolean isSafe(int v, int[][] graph, int[] color, int c) {
        for (int i = 0; i < N; i++) {
            if (graph[v][i] == 1 && color[i] == c) return false;
        }
        return true;
    }

    static boolean colorGraph(int v, int[][] graph, int[] color, int m) {
        if (v == N) return true;
        for (int c = 1; c <= m; c++) {
            if (isSafe(v, graph, color, c)) {
                color[v] = c;
                if (colorGraph(v + 1, graph, color, m)) return true;
                color[v] = 0;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] graph = new int[N][N];

        System.out.println("Enter 4x4 adjacency matrix (0 or 1):");
        for (int i = 0; i < N; i++)
            for (int j = 0; j < N; j++) graph[i][j] = sc.nextInt();

        System.out.print("Enter number of colors (m): ");
        int m = sc.nextInt();

        int[] color = new int[N];
        if (colorGraph(0, graph, color, m)) {
            System.out.println("Coloring possible! Assigned colors (1.." + m + "):");
            for (int i = 0; i < N; i++) System.out.println("Node " + i + " -> Color " + color[i]);
        } else {
            System.out.println("Not possible to color the 4-node graph with " + m + " colors.");
        }
        System.out.println("Worst-case Time Complexity: O(m^N) | Space Complexity: O(N)");
        sc.close();
    }
}