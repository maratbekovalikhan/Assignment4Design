package code.graph.scc;
import java.util.*;

public class TarjanSCC {
    private final Graph g;
    private int time = 0, compCount = 0;
    private int[] disc, low, compId;
    private boolean[] stackMember;
    private Deque<Integer> stack;

    public TarjanSCC(Graph g) {
        this.g = g;
        int n = g.n;
        disc = new int[n];
        low = new int[n];
        compId = new int[n];
        Arrays.fill(disc, -1);
        Arrays.fill(compId, -1);
        stackMember = new boolean[n];
        stack = new ArrayDeque<>();

        for (int i = 0; i < n; i++)
            if (disc[i] == -1)
                dfs(i);
    }

    private void dfs(int u) {
        disc[u] = low[u] = time++;
        stack.push(u);
        stackMember[u] = true;

        for (Graph.Edge e : g.adj[u]) {
            int v = e.v;
            if (disc[v] == -1) {
                dfs(v);
                low[u] = Math.min(low[u], low[v]);
            } else if (stackMember[v]) {
                low[u] = Math.min(low[u], disc[v]);
            }
        }

        if (low[u] == disc[u]) {
            while (true) {
                int w = stack.pop();
                stackMember[w] = false;
                compId[w] = compCount;
                if (w == u) break;
            }
            compCount++;
        }
    }

    public int[] getComponentIds() { return compId; }
    public int getComponentCount() { return compCount; }

    public List<List<Integer>> getComponents() {
        List<List<Integer>> comps = new ArrayList<>();
        for (int i = 0; i < compCount; i++) comps.add(new ArrayList<>());
        for (int v = 0; v < g.n; v++) comps.get(compId[v]).add(v);
        return comps;
    }
}
