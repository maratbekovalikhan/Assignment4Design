package code.graph.topo;
import code.graph.scc.Graph;
import code.graph.scc.TarjanSCC;
import java.util.*;

public class Condensation {
    public final int compCount;
    public final List<Integer>[] adj;

    public Condensation(Graph g, TarjanSCC scc) {
        this.compCount = scc.getComponentCount();
        adj = new ArrayList[compCount];
        for (int i = 0; i < compCount; i++) adj[i] = new ArrayList<>();

        int[] id = scc.getComponentIds();
        Set<Long> seen = new HashSet<>();

        for (int u = 0; u < g.n; u++) {
            for (Graph.Edge e : g.adj[u]) {
                int cu = id[u], cv = id[e.v];
                if (cu != cv) {
                    long key = ((long)cu << 32) | (cv & 0xffffffffL);
                    if (!seen.contains(key)) {
                        seen.add(key);
                        adj[cu].add(cv);
                    }
                }
            }
        }
    }
}
