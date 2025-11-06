package code.app;
import graph.scc.*;
import graph.topo.*;
import graph.dagsp.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Graph g = new Graph(8);
        g.addEdge(0, 1, 3);
        g.addEdge(1, 2, 2);
        g.addEdge(2, 3, 4);
        g.addEdge(3, 1, 1);
        g.addEdge(4, 5, 2);
        g.addEdge(5, 6, 5);
        g.addEdge(6, 7, 1);

        System.out.println("=== Assignment 4 Analysis ===");

        long startScc = System.nanoTime();
        TarjanSCC scc = new TarjanSCC(g);
        long endScc = System.nanoTime();
        double timeScc = (endScc - startScc) / 1_000_000.0;

        System.out.println("\n--- SCC (Tarjan) ---");
        System.out.println("SCC count: " + scc.getComponentCount());
        List<List<Integer>> comps = scc.getComponents();
        for (int i = 0; i < comps.size(); i++)
            System.out.println("Component " + i + ": " + comps.get(i));
        System.out.printf("Execution time: %.4f ms%n", timeScc);

        long startCond = System.nanoTime();
        Condensation cond = new Condensation(g, scc);
        long endCond = System.nanoTime();
        double timeCond = (endCond - startCond) / 1_000_000.0;

        System.out.println("\n--- Condensation Graph ---");
        for (int i = 0; i < cond.adj.length; i++)
            System.out.println("C" + i + " -> " + cond.adj[i]);
        System.out.printf("Execution time: %.4f ms%n", timeCond);

        long startTopo = System.nanoTime();
        List<Integer> topo = KahnTopo.topoOrder(cond.adj);
        long endTopo = System.nanoTime();
        double timeTopo = (endTopo - startTopo) / 1_000_000.0;

        System.out.println("\n--- Topological Order ---");
        System.out.println(topo);
        System.out.printf("Execution time: %.4f ms%n", timeTopo);

        int m = cond.adj.length;
        List<int[]>[] dagAdj = new ArrayList[m];
        for (int i = 0; i < m; i++) dagAdj[i] = new ArrayList<>();
        for (int u = 0; u < m; u++)
            for (int v : cond.adj[u])
                dagAdj[u].add(new int[]{v, 1});

        DagSP dsp = new DagSP(dagAdj);
        long startSP = System.nanoTime();
        long[] shortest = dsp.shortestFrom(0, topo);
        long endSP1 = System.nanoTime();
        long[] longest = dsp.longestFrom(0, topo);
        long endSP2 = System.nanoTime();
        double timeShortest = (endSP1 - startSP) / 1_000_000.0;
        double timeLongest = (endSP2 - endSP1) / 1_000_000.0;

        System.out.println("\n--- DAG Shortest / Longest Paths ---");
        System.out.println("Shortest: " + Arrays.toString(shortest));
        System.out.println("Longest : " + Arrays.toString(longest));
        System.out.printf("Shortest path time: %.4f ms%n", timeShortest);
        System.out.printf("Longest path time : %.4f ms%n", timeLongest);

        System.out.println("\n=== Summary of Execution Times ===");
        System.out.printf("Tarjan SCC        : %.4f ms%n", timeScc);
        System.out.printf("Condensation Graph: %.4f ms%n", timeCond);
        System.out.printf("Topological Sort  : %.4f ms%n", timeTopo);
        System.out.printf("Shortest Path (DAG): %.4f ms%n", timeShortest);
        System.out.printf("Longest Path (DAG) : %.4f ms%n", timeLongest);
        System.out.println("==================================");
    }
}
