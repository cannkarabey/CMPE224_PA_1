//-----------------------------------------------------
// Title: Scheduler Graph class
// Author: Yusuf/Karabey
// ID: 14857072936
// Section: 2
// Assignment: 1
// Description: This class reads an undirected graph of islands (0..N-1) and sea bridges (edges), 
// identifies all critical bridges (edges whose removal disconnects the graph), and prints them 
// in lexicographic order followed by the total count, per spec.
//----------------------------------------------------- 

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.StringTokenizer;

public class Question1 {

    /**
     * Summary: Program entry point. Reads input, builds the graph, computes bridges, prints output.
     * Precondition: Standard input provides a valid graph in the specified format.
     * Postcondition: Critical bridges are printed in required format; then total count is printed.
     */
    public static void main(String[] args) throws IOException {
        FastScanner scanner = new FastScanner();
        Integer nObj = scanner.nextIntOrNull();
        if (nObj == null) {
            return; // no input
        }
        int n = nObj;
        int m = scanner.nextInt();

        AdjacencyListGraph graph = new AdjacencyListGraph(n);
        for (int i = 0; i < m; i++) {
            int u = scanner.nextInt();
            int v = scanner.nextInt();
            graph.addUndirectedEdge(u, v);
        }

        List<IntPair> bridges = findCriticalBridges(graph);

        if (!bridges.isEmpty()) {
            System.out.println("Bridge list:");
            for (IntPair p : bridges) {
                System.out.println(p.first + " " + p.second);
            }
        }
        System.out.println("Total bridges: " + bridges.size());
    }

    /**
     * Summary: Computes all critical bridges of an undirected graph using DFS low-link technique.
     * Precondition: Graph is undirected, vertices are 0..N-1, adjacency lists are initialized.
     * Postcondition: Returns a sorted list of bridge edges (u, v) with u < v, lexicographically.
     */
    private static List<IntPair> findCriticalBridges(AdjacencyListGraph graph) {
        int n = graph.numVertices();
        int[] discoveryTime = new int[n];
        int[] lowLink = new int[n];
        int[] parent = new int[n];
        boolean[] visited = new boolean[n];
        TimeCounter timeCounter = new TimeCounter();
        List<IntPair> bridges = new ArrayList<>();

        for (int start = 0; start < n; start++) {
            if (!visited[start]) {
                parent[start] = -1;
                dfsBridge(start, graph, visited, discoveryTime, lowLink, parent, timeCounter, bridges);
            }
        }

        // Normalize endpoints (u < v) and sort lexicographically
        for (int i = 0; i < bridges.size(); i++) {
            IntPair p = bridges.get(i);
            if (p.first > p.second) {
                bridges.set(i, new IntPair(p.second, p.first));
            }
        }

        Collections.sort(bridges, new Comparator<IntPair>() {
            @Override
            public int compare(IntPair a, IntPair b) {
                if (a.first != b.first) return Integer.compare(a.first, b.first);
                return Integer.compare(a.second, b.second);
            }
        });

        return bridges;
    }

    /**
     * Summary: Depth-first search that computes discovery and low-link values and records bridges.
     * Precondition: Caller initializes parent[root] = -1 for each DFS tree root; arrays sized to N.
     * Postcondition: All bridge edges encountered from the given vertex are appended to 'bridges'.
     */
    private static void dfsBridge(
            int u,
            AdjacencyListGraph graph,
            boolean[] visited,
            int[] discoveryTime,
            int[] lowLink,
            int[] parent,
            TimeCounter timeCounter,
            List<IntPair> bridges
    ) {
        visited[u] = true;
        discoveryTime[u] = lowLink[u] = ++timeCounter.time;

        for (int v : graph.neighbors(u)) {
            if (!visited[v]) {
                parent[v] = u;
                dfsBridge(v, graph, visited, discoveryTime, lowLink, parent, timeCounter, bridges);
                lowLink[u] = Math.min(lowLink[u], lowLink[v]);

                // Bridge condition: if the lowest reachable discovery time from v is greater than u's discovery
                if (lowLink[v] > discoveryTime[u]) {
                    bridges.add(new IntPair(u, v));
                }
            } else if (v != parent[u]) {
                // Back edge
                lowLink[u] = Math.min(lowLink[u], discoveryTime[v]);
            }
        }
    }

    /**
     * Summary: Simple pair of integers representing an edge.
     * Precondition: Values are valid vertex identifiers.
     * Postcondition: Immutable pair instance is created.
     */
    private static final class IntPair {
        final int first;
        final int second;
        IntPair(int first, int second) {
            this.first = first;
            this.second = second;
        }
    }

    /**
     * Summary: Monotonic counter holder for DFS time.
     * Precondition: None.
     * Postcondition: Can be used across recursive calls to increment DFS time.
     */
    private static final class TimeCounter {
        int time = 0;
    }

    /**
     * Summary: Adjacency-list graph implementation for an undirected graph.
     * Precondition: Vertex count is non-negative; vertex IDs are 0..n-1.
     * Postcondition: Supports adding undirected edges and neighbor iteration.
     */
    private static final class AdjacencyListGraph {
        private final int vertexCount;
        private final List<List<Integer>> adjacency;

        AdjacencyListGraph(int vertexCount) {
            this.vertexCount = vertexCount;
            this.adjacency = new ArrayList<>(vertexCount);
            for (int i = 0; i < vertexCount; i++) {
                adjacency.add(new ArrayList<Integer>());
            }
        }

        /**
         * Summary: Adds an undirected edge between u and v.
         * Precondition: 0 <= u,v < n and u != v; no parallel edges expected in input.
         * Postcondition: u appears in adj[v] and v appears in adj[u].
         */
        void addUndirectedEdge(int u, int v) {
            adjacency.get(u).add(v);
            adjacency.get(v).add(u);
        }

        /**
         * Summary: Returns the number of vertices.
         * Precondition: None.
         * Postcondition: Vertex count is returned.
         */
        int numVertices() {
            return vertexCount;
        }

        /**
         * Summary: Returns neighbors of vertex u.
         * Precondition: 0 <= u < n.
         * Postcondition: List of neighbor vertex IDs is returned.
         */
        List<Integer> neighbors(int u) {
            return adjacency.get(u);
        }
    }

    /**
     * Summary: Fast scanner for reading integers from stdin.
     * Precondition: Input is available on System.in.
     * Postcondition: Provides nextInt()/nextIntOrNull() to read tokens as integers.
     */
    private static final class FastScanner {
        private final BufferedReader reader;
        private StringTokenizer tokenizer;

        FastScanner() {
            reader = new BufferedReader(new InputStreamReader(System.in));
        }

        String next() throws IOException {
            while (tokenizer == null || !tokenizer.hasMoreElements()) {
                String line = reader.readLine();
                if (line == null) return null;
                tokenizer = new StringTokenizer(line);
            }
            return tokenizer.nextToken();
        }

        Integer nextIntOrNull() throws IOException {
            String token = next();
            return token == null ? null : Integer.parseInt(token);
        }

        int nextInt() throws IOException {
            String token = next();
            if (token == null) throw new IOException("Unexpected end of input");
            return Integer.parseInt(token);
        }
    }
}


