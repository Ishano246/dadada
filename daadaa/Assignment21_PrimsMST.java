import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Assignment21_PrimsMST {
    static class Edge {
        int to, weight;
        Edge(int to, int weight) { this.to = to; this.weight = weight; }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of vertices (V) and edges (E): ");
        int V = sc.nextInt(), E = sc.nextInt();

        List<List<Edge>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) adj.add(new ArrayList<>());

        System.out.println("Enter undirected edges (u v weight) using 0-based indices:");
        for (int i = 0; i < E; i++) {
            int u = sc.nextInt(), v = sc.nextInt(), w = sc.nextInt();
            adj.get(u).add(new Edge(v, w));
            adj.get(v).add(new Edge(u, w));
        }

        System.out.print("Enter starting vertex (0 to " + (V - 1) + "): ");
        int start = sc.nextInt();

        boolean[] visited = new boolean[V];
        PriorityQueue<Edge> pq = new PriorityQueue<>(Comparator.comparingInt(e -> e.weight));
        pq.add(new Edge(start, 0));

        int mstWeight = 0, count = 0;
        System.out.println("MST Edges added:");
        while (!pq.isEmpty() && count < V) {
            Edge curr = pq.poll();
            if (visited[curr.to]) continue;
            visited[curr.to] = true;
            mstWeight += curr.weight;
            count++;
            if (curr.to != start) {
                System.out.println("-> Vertex " + curr.to + " (edge weight " + curr.weight + ")");
            }
            for (Edge nxt : adj.get(curr.to)) {
                if (!visited[nxt.to]) pq.add(nxt);
            }
        }

        System.out.println("Total MST Weight: " + mstWeight);
        System.out.println("Time Complexity: O(E log V) | Space Complexity: O(V + E)");
        sc.close();
    }
}