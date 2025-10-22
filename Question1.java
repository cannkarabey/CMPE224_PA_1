//-----------------------------------------------------
// Title: Critical Bridges Finder
// Author: Yusuf Karabey
// ID: 14857072936
// Section: 2
// Assignment: 1
// Description: This program finds critical bridges in an undirected graph.
// A critical bridge is an edge whose removal disconnects the graph.
// The algorithm uses DFS with discovery time and low-link values to identify
// edges that are critical for maintaining graph connectivity.
//-----------------------------------------------------

import java.util.*;

/**
 * Main class that implements the critical bridges finding algorithm.
 * This class reads input from standard input, builds a graph representation,
 * finds all critical bridges, and outputs them in the required format.
 */
public class Question1 {
    
    /**
     * Main method - Entry point of the program.
     * Reads graph input, processes it, and outputs critical bridges.
     */
    public static void main(String[] args) {
        // Scanner object to read input from standard input
        Scanner scanner = new Scanner(System.in);
        
        // Read the number of vertices (islands) and edges (bridges)
        // V represents the total number of vertices in the graph
        int V = scanner.nextInt();
        // E represents the total number of edges in the graph
        int E = scanner.nextInt();
        
        // Create a new Graph object with V vertices
        // This initializes an empty graph with adjacency lists
        Graph graph = new Graph(V);
        
        // Read each edge and add it to the graph
        // Each edge represents a bridge between two islands
        for (int i = 0; i < E; i++) {
            // Read the two vertices connected by this edge
            int u = scanner.nextInt();  // First vertex of the edge
            int v = scanner.nextInt();  // Second vertex of the edge
            // Add the undirected edge to the graph
            graph.addEdge(u, v);
        }
        
        // Find all critical bridges in the graph using DFS algorithm
        // This returns a list of edges that are critical bridges
        ArrayList<Edge> bridges = graph.findBridges();
        
        // Output the results according to the required format
        if (bridges.size() > 0) {
            // Print header if there are bridges found
            System.out.println("Bridge list:");
            // Print each bridge as "u v" format
            for (Edge bridge : bridges) {
                System.out.println(bridge.u + " " + bridge.v);
            }
        }
        // Always print the total number of bridges found
        System.out.println("Total bridges: " + bridges.size());
        
        // Close the scanner to free resources
        scanner.close();
    }
}

/**
 * Graph class that represents an undirected graph using adjacency lists.
 * This implementation follows the structure shown in the lecture slides.
 * Each vertex has an adjacency list containing all vertices it's connected to.
 * This class provides methods to add edges and find critical bridges.
 */
class Graph {
    // Number of vertices in the graph (islands in our problem)
    private final int V;
    // Array of adjacency lists - each index represents a vertex
    // adj[v] contains all vertices connected to vertex v
    private ArrayList<Integer>[] adj;
    
    //--------------------------------------------------------
    // Summary: Creates an empty graph with the specified number of vertices.
    // Precondition: V is a non-negative integer representing the number of vertices.
    // Postcondition: A graph with V vertices is created, each with an empty adjacency list.
    //--------------------------------------------------------
    @SuppressWarnings("unchecked")
    public Graph(int V) {
        // Store the number of vertices
        this.V = V;
        // Create array of ArrayList objects for adjacency lists
        // SuppressWarnings is needed because of generic array creation
        adj = (ArrayList<Integer>[]) new ArrayList[V];
        // Initialize each adjacency list as an empty ArrayList
        for (int v = 0; v < V; v++) {
            adj[v] = new ArrayList<Integer>();
        }
    }
    
    //--------------------------------------------------------
    // Summary: Adds an undirected edge between two vertices.
    // Precondition: v and w are valid vertex indices (0 <= v,w < V).
    // Postcondition: An undirected edge is added between vertices v and w.
    //--------------------------------------------------------
    public void addEdge(int v, int w) {
        // Add w to the adjacency list of v (v -> w)
        adj[v].add(w);
        // Add v to the adjacency list of w (w -> v)
        // This makes the edge undirected
        adj[w].add(v);
    }
    
    //--------------------------------------------------------
    // Summary: Returns the adjacency list for a given vertex.
    // Precondition: v is a valid vertex index (0 <= v < V).
    // Postcondition: Returns an iterable collection of vertices adjacent to v.
    //--------------------------------------------------------
    public Iterable<Integer> adj(int v) {
        // Return the adjacency list for vertex v
        // This allows iteration over all neighbors of vertex v
        return adj[v];
    }
    
    //--------------------------------------------------------
    // Summary: Returns the number of vertices in the graph.
    // Precondition: None.
    // Postcondition: Returns the total number of vertices in the graph.
    //--------------------------------------------------------
    public int V() {
        // Return the total number of vertices in the graph
        return V;
    }
    
    //--------------------------------------------------------
    // Summary: Finds all critical bridges in the graph using DFS algorithm.
    // Precondition: Graph is properly initialized with vertices and edges.
    // Postcondition: Returns a sorted list of all critical bridges in the graph.
    //--------------------------------------------------------
    public ArrayList<Edge> findBridges() {
        // Array to track which vertices have been visited during DFS
        boolean[] visited = new boolean[V];
        // Array to store discovery time of each vertex during DFS traversal
        int[] disc = new int[V];
        // Array to store low-link value of each vertex
        // Low-link is the earliest discovery time reachable from this vertex
        int[] low = new int[V];
        // Array to store parent of each vertex in the DFS tree
        int[] parent = new int[V];
        // Counter for discovery time during DFS
        int time = 0;
        
        // List to store all critical bridges found
        ArrayList<Edge> bridges = new ArrayList<>();
        
        // Initialize all arrays with default values
        for (int i = 0; i < V; i++) {
            parent[i] = -1;      // No parent initially
            visited[i] = false;  // No vertices visited initially
        }
        
        // Run DFS from each unvisited vertex to handle disconnected components
        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                // Start DFS from unvisited vertex i
                dfs(i, visited, disc, low, parent, time, bridges);
            }
        }
        
        // Sort bridges lexicographically as required by the problem
        Collections.sort(bridges);
        
        return bridges;
    }
    
    //--------------------------------------------------------
    // Summary: Performs DFS traversal to identify critical bridges.
    // Precondition: u is a valid vertex, all arrays are properly initialized.
    // Postcondition: Updates discovery times, low values, and adds bridges to the list.
    //--------------------------------------------------------
    private void dfs(int u, boolean[] visited, int[] disc, int[] low, 
                    int[] parent, int time, ArrayList<Edge> bridges) {
        
        // Mark current vertex as visited
        visited[u] = true;
        // Set discovery time and initial low-link value for vertex u
        disc[u] = low[u] = ++time;
        
        // Explore all neighbors of vertex u
        for (int v : adj[u]) {
            if (!visited[v]) {
                // v is not visited - this is a tree edge
                // Set u as parent of v in DFS tree
                parent[v] = u;
                // Recursively visit v
                dfs(v, visited, disc, low, parent, time, bridges);
                
                // After returning from DFS of v, update low-link of u
                // low[u] = minimum of current low[u] and low[v]
                low[u] = Math.min(low[u], low[v]);
                
                // Check if edge u-v is a critical bridge
                // A bridge exists if low[v] > disc[u]
                // This means v cannot reach any ancestor of u
                if (low[v] > disc[u]) {
                    // Add bridge to list (ensure u < v for consistent ordering)
                    if (u < v) {
                        bridges.add(new Edge(u, v));
                    } else {
                        bridges.add(new Edge(v, u));
                    }
                }
            }
            // v is already visited and not parent of u - this is a back edge
            else if (v != parent[u]) {
                // Update low-link of u using discovery time of v
                low[u] = Math.min(low[u], disc[v]);
            }
        }
    }
}

/**
 * Edge class to represent a bridge (critical edge) in the graph.
 * This class implements Comparable interface to enable sorting of edges
 * in lexicographic order as required by the problem specification.
 */
class Edge implements Comparable<Edge> {
    // First vertex of the edge
    int u;
    // Second vertex of the edge
    int v;
    
    /**
     * Constructor to create a new edge between two vertices.
     * @param u First vertex of the edge
     * @param v Second vertex of the edge
     */
    public Edge(int u, int v) {
        // Store the first vertex
        this.u = u;
        // Store the second vertex
        this.v = v;
    }
    
    //--------------------------------------------------------
    // Summary: Compares two edges lexicographically for sorting.
    // Precondition: other is a valid Edge object.
    // Postcondition: Returns negative, zero, or positive integer based on comparison.
    //--------------------------------------------------------
    public int compareTo(Edge other) {
        // First compare by the first vertex (u)
        if (this.u != other.u) {
            return Integer.compare(this.u, other.u);
        }
        // If first vertices are equal, compare by second vertex (v)
        return Integer.compare(this.v, other.v);
    }
}


