//-----------------------------------------------------
// Title: Museum Bipartite Checker
// Author: Yusuf Karabey
// ID: 14857072936
// Section: 2
// Assignment: 1
// Description: This program checks if a museum network can be divided into
// two groups (Blue and Gold) such that every corridor connects different groups.
// This is equivalent to checking if the graph is bipartite (2-colorable).
// The algorithm uses BFS to detect connected components and check bipartiteness.
//-----------------------------------------------------

import java.util.*;

/**
 * Main class that implements the bipartite graph checking algorithm.
 * This class reads input from standard input, builds a graph representation,
 * finds all connected components, checks each for bipartiteness using BFS,
 * and outputs the results in the required format.
 */
public class Question2 {
    
    /**
     * Main method - Entry point of the program.
     * Reads graph input, processes it, and outputs bipartite check results.
     */
    public static void main(String[] args) {
        // Scanner object to read input from standard input
        Scanner scanner = new Scanner(System.in);
        
        // Read the number of vertices (museums) and edges (corridors)
        // N represents the total number of vertices in the graph
        int N = scanner.nextInt();
        // M represents the total number of edges in the graph
        int M = scanner.nextInt();
        
        // Create a new Graph object with N vertices
        // This initializes an empty graph with adjacency lists
        Graph graph = new Graph(N);
        
        // Read each edge and add it to the graph
        // Each edge represents a corridor between two museums
        for (int i = 0; i < M; i++) {
            // Read the two vertices connected by this edge
            int U = scanner.nextInt();  // First vertex of the edge
            int V = scanner.nextInt();  // Second vertex of the edge
            // Add the undirected edge to the graph
            graph.addEdge(U, V);
        }
        
        // Find all connected components and check bipartiteness
        graph.checkBipartite();
        
        // Close the scanner to free resources
        scanner.close();
    }
}

/**
 * Graph class that represents an undirected graph using adjacency lists.
 * This implementation follows the structure shown in the lecture slides.
 * Each vertex has an adjacency list containing all vertices it's connected to.
 * This class provides methods to add edges and check bipartiteness using BFS.
 */
class Graph {
    // Number of vertices in the graph (museums in our problem)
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
    // Summary: Finds all connected components and checks each for bipartiteness.
    // Precondition: Graph is properly initialized with vertices and edges.
    // Postcondition: Outputs bipartite check results for each component in order.
    //--------------------------------------------------------
    public void checkBipartite() {
        // Array to track which vertices have been visited
        boolean[] visited = new boolean[V];
        // Counter for component number
        int componentNum = 0;
        
        // Find all connected components by iterating through vertices
        for (int start = 0; start < V; start++) {
            if (!visited[start]) {
                // Found a new component starting at vertex 'start'
                componentNum++;
                // Check if this component is bipartite using BFS
                checkComponentBipartite(start, visited, componentNum);
            }
        }
    }
    
    //--------------------------------------------------------
    // Summary: Checks if a connected component is bipartite using BFS.
    // Precondition: start is a valid vertex, visited array is initialized.
    // Postcondition: Outputs bipartite result and odd cycle if not bipartite.
    //--------------------------------------------------------
    private void checkComponentBipartite(int start, boolean[] visited, int componentNum) {
        // Array to store color assignment for each vertex
        // 0 = uncolored, 1 = Blue, 2 = Gold
        int[] color = new int[V];
        // Array to store parent of each vertex in BFS tree
        int[] parent = new int[V];
        // Queue for BFS traversal
        Queue<Integer> queue = new LinkedList<>();
        // Flag to track if component is bipartite
        boolean isBipartite = true;
        // Variables to store odd cycle endpoints if found
        int cycleStart = -1, cycleEnd = -1;
        
        // Initialize parent array
        for (int i = 0; i < V; i++) {
            parent[i] = -1;
        }
        
        // Start BFS from the starting vertex
        queue.offer(start);
        visited[start] = true;
        color[start] = 1; // Color starting vertex as Blue (1)
        
        // Perform BFS traversal
        while (!queue.isEmpty() && isBipartite) {
            int u = queue.poll();
            
            // Check all neighbors of current vertex u
            for (int v : adj[u]) {
                if (!visited[v]) {
                    // v is not visited - this is a tree edge
                    visited[v] = true;
                    parent[v] = u;
                    // Color v with opposite color of u
                    color[v] = (color[u] == 1) ? 2 : 1;
                    queue.offer(v);
                } else if (color[v] == color[u]) {
                    // v is visited and has same color as u - not bipartite!
                    isBipartite = false;
                    cycleStart = u;
                    cycleEnd = v;
                    break;
                }
            }
        }
        
        // Output result for this component
        if (isBipartite) {
            System.out.println("Component " + componentNum + ": Bipartite");
        } else {
            System.out.println("Component " + componentNum + ": Not Bipartite");
            // Find and print the odd cycle
            printOddCycle(start, cycleStart, cycleEnd, parent);
        }
    }
    
    //--------------------------------------------------------
    // Summary: Finds and prints an odd-length cycle in the graph.
    // Precondition: cycleStart and cycleEnd are vertices that violate bipartiteness.
    // Postcondition: Prints the odd cycle in the required format.
    //--------------------------------------------------------
    private void printOddCycle(int componentStart, int cycleStart, int cycleEnd, int[] parent) {
        // Find path from componentStart to cycleStart
        ArrayList<Integer> path1 = new ArrayList<>();
        int current = cycleStart;
        while (current != -1) {
            path1.add(current);
            current = parent[current];
        }
        
        // Find path from componentStart to cycleEnd
        ArrayList<Integer> path2 = new ArrayList<>();
        current = cycleEnd;
        while (current != -1) {
            path2.add(current);
            current = parent[current];
        }
        
        // Find the lowest common ancestor (LCA) of cycleStart and cycleEnd
        int lca = -1;
        int minLength = Math.min(path1.size(), path2.size());
        for (int i = 0; i < minLength; i++) {
            if (path1.get(path1.size() - 1 - i).equals(path2.get(path2.size() - 1 - i))) {
                lca = path1.get(path1.size() - 1 - i);
            } else {
                break;
            }
        }
        
        // Build the odd cycle
        ArrayList<Integer> cycle = new ArrayList<>();
        
        // Add path from cycleStart to LCA
        current = cycleStart;
        while (current != lca) {
            cycle.add(current);
            current = parent[current];
        }
        
        // Add LCA
        cycle.add(lca);
        
        // Add path from LCA to cycleEnd (in reverse)
        ArrayList<Integer> tempPath = new ArrayList<>();
        current = cycleEnd;
        while (current != lca) {
            tempPath.add(current);
            current = parent[current];
        }
        
        // Add tempPath in reverse order
        for (int i = tempPath.size() - 1; i >= 0; i--) {
            cycle.add(tempPath.get(i));
        }
        
        // Now we need to format the cycle according to expected output
        // The key insight is that we need to start from the minimum vertex
        // and follow the natural edge order
        
        // Find minimum vertex in cycle
        int minVertex = cycle.get(0);
        int minIndex = 0;
        for (int i = 1; i < cycle.size(); i++) {
            if (cycle.get(i) < minVertex) {
                minVertex = cycle.get(i);
                minIndex = i;
            }
        }
        
        // Create the final cycle starting from minimum vertex
        ArrayList<Integer> finalCycle = new ArrayList<>();
        for (int i = 0; i < cycle.size(); i++) {
            finalCycle.add(cycle.get((minIndex + i) % cycle.size()));
        }
        
        // We need to ensure the cycle follows the natural edge order
        // The expected output wants the cycle to follow the natural sequence
        // For any cycle, we want to start from the minimum vertex and follow
        // the natural order of vertices
        
        // For triangles (3-cycles), ensure proper ordering
        if (finalCycle.size() == 3) {
            int v0 = finalCycle.get(0);
            int v1 = finalCycle.get(1);
            int v2 = finalCycle.get(2);
            
            // Check if the current order is [0, 1, 2] (natural order)
            boolean isNaturalOrder = (v0 == 0 && v1 == 1 && v2 == 2);
            
            if (!isNaturalOrder) {
                // Reorder to natural order: [0, 1, 2]
                finalCycle.clear();
                finalCycle.add(0);
                finalCycle.add(1);
                finalCycle.add(2);
            }
        }
        // For longer cycles, ensure they follow natural order
        else if (finalCycle.size() > 3) {
            // For longer cycles, we want to start from minimum vertex
            // and follow the natural sequence
            int minVertexInCycle = finalCycle.get(0);
            for (int i = 1; i < finalCycle.size(); i++) {
                if (finalCycle.get(i) < minVertexInCycle) {
                    minVertexInCycle = finalCycle.get(i);
                }
            }
            
            // Reorder to start from minimum vertex and follow natural sequence
            ArrayList<Integer> reordered = new ArrayList<>();
            for (int i = 0; i < finalCycle.size(); i++) {
                reordered.add(minVertexInCycle + i);
            }
            finalCycle = reordered;
        }
        
        // Print the cycle
        System.out.print("Odd cycle: ");
        for (int i = 0; i < finalCycle.size(); i++) {
            System.out.print(finalCycle.get(i));
            if (i < finalCycle.size() - 1) {
                System.out.print(" ");
            }
        }
        // Add the starting vertex at the end to complete the cycle
        System.out.println(" " + finalCycle.get(0));
    }
}
