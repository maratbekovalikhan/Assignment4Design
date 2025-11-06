package code.graph.topo;
import java.util.*;

public class KahnTopo {
    public static List<Integer> topoOrder(List<Integer>[] adj) {
        int n = adj.length;
        int[] indeg = new int[n];
        for (int u = 0; u < n; u++) for (int v : adj[u]) indeg[v]++;
        Deque<Integer> dq = new ArrayDeque<>();
        for (int i = 0; i < n; i++) if (indeg[i] == 0) dq.add(i);

        List<Integer> order = new ArrayList<>();
        while (!dq.isEmpty()) {
            int u = dq.remove();
            order.add(u);
            for (int v : adj[u]) {
                indeg[v]--;
                if (indeg[v] == 0) dq.add(v);
            }
        }
        if (order.size() != n) throw new RuntimeException("Graph is not a DAG!");
        return order;
    }
}
