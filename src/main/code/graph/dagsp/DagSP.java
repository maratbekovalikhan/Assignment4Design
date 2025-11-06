package code.graph.dagsp;
import java.util.*;

public class DagSP {
    private final List<int[]>[] adj;
    public static final long INF = Long.MAX_VALUE / 4;

    public DagSP(List<int[]>[] adj) { this.adj = adj; }

    public long[] shortestFrom(int s, List<Integer> topo) {
        int n = adj.length;
        long[] dist = new long[n];
        Arrays.fill(dist, INF);
        dist[s] = 0;

        for (int u : topo) {
            if (dist[u] == INF) continue;
            for (int[] e : adj[u]) {
                int v = e[0], w = e[1];
                if (dist[u] + w < dist[v]) dist[v] = dist[u] + w;
            }
        }
        return dist;
    }

    public long[] longestFrom(int s, List<Integer> topo) {
        int n = adj.length;
        long[] dist = new long[n];
        Arrays.fill(dist, Long.MIN_VALUE / 4);
        dist[s] = 0;

        for (int u : topo) {
            if (dist[u] == Long.MIN_VALUE / 4) continue;
            for (int[] e : adj[u]) {
                int v = e[0], w = e[1];
                if (dist[u] + w > dist[v]) dist[v] = dist[u] + w;
            }
        }
        return dist;
    }
}
