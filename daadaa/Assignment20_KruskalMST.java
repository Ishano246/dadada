import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Assignment20_KruskalMST {
    static class Edge implements Comparable<Edge> {
        int u, v, w;
        Edge(int u, int v, int w) { this.u = u; this.v = v; this.w = w; }
        public int compareTo(Edge o) { return Integer.compare(this.w, o.w); }
    }

    static class DSU {
        int[] parent, rank;
        DSU(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) parent[i] = i;
        }
        int find(int x) {
            if (parent[x] != x) parent[x] = find(parent[x]);
            return parent[x];
        }
        boolean union(int a, int b) {
            int ra = find(a), rb = find(b);
            if (ra == rb) return false;
            if (rank[ra] < rank[rb]) parent[ra] = rb;
            else if (rank[rb] < rank[ra]) parent[rb] = ra;
            else { parent[rb] = ra; rank[ra]++; }
            return true;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of vertices (V) and edges (E): ");
        int V = sc.nextInt(), E = sc.nextInt();
        Edge[] edges = new Edge[E];

        System.out.println("Enter edges (u v weight) using 0-based vertex indices:");
        for (int i = 0; i < E; i++) {
            edges[i] = new Edge(sc.nextInt(), sc.nextInt(), sc.nextInt());
        }

        Arrays.sort(edges);
        DSU dsu = new DSU(V);
        List<Edge> mst = new ArrayList<>();
        int mstWeight = 0;

        for (Edge e : edges) {
            if (dsu.union(e.u, e.v)) {
                mst.add(e);
                mstWeight += e.w;
                if (mst.size() == V - 1) break;
            }
        }

        System.out.println("Edges in MST:");
        for (Edge e : mst) System.out.println(e.u + " - " + e.v + " (weight " + e.w + ")");
        System.out.println("Total MST Weight: " + mstWeight);
        System.out.println("Time Complexity: O(E log E) | Space Complexity: O(V + E)");
        sc.close();
    }
}