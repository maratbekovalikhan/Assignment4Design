package code.graph.scc;
import java.util.*;

public class Graph {
    public final int n;
    public final List<Edge>[] adj;

    public Graph(int n) {
        this.n = n;
        adj = new ArrayList[n];
        for (int i = 0; i < n; i++) adj[i] = new ArrayList<>();
    }

    public void addEdge(int u, int v, int w) {
        adj[u].add(new Edge(u, v, w));
    }

    public static class Edge {
        public final int u, v, w;
        public Edge(int u, int v, int w) { this.u = u; this.v = v; this.w = w; }
        public String toString() { return "(" + u + "→" + v + ", w=" + w + ")"; }
    }
}
