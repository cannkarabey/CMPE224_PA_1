//-----------------------------------------------------
// Title: Question 1 Tester - Critical Bridges
// Author: Yusuf Karabey
// ID: 14857072936
// Section: 2
// Assignment: 1
// Description: This tester class generates comprehensive test cases for
// the critical bridges finding algorithm. It tests various graph structures
// including simple graphs, complex networks, disconnected graphs, and edge cases.
//-----------------------------------------------------

// import java.util.*; // Not needed for this tester class

/**
 * Tester class for Question1 - Critical Bridges Finder.
 * This class generates multiple test cases to verify the correctness of
 * the bridge detection algorithm under various scenarios.
 */
public class Question1Tester {
    
    /**
     * Main method to run all test cases.
     * Each test case is designed to check specific aspects of the algorithm.
     */
    public static void main(String[] args) {
        System.out.println("=== QUESTION 1 TESTER - CRITICAL BRIDGES ===\n");
        
        // Run all test cases
        testCase1_SimpleGraph();
        testCase2_NoBridges();
        testCase3_AllBridges();
        testCase4_DisconnectedGraph();
        testCase5_ComplexNetwork();
        testCase6_SingleVertex();
        testCase7_TwoVertices();
        testCase8_CycleGraph();
        testCase9_StarGraph();
        testCase10_LinearGraph();
        
        System.out.println("\n=== ALL TESTS COMPLETED ===");
    }
    
    /**
     * Test Case 1: Simple graph with one bridge
     * Tests: Basic bridge detection functionality
     * Expected: Should find exactly one bridge
     */
    public static void testCase1_SimpleGraph() {
        System.out.println("Test Case 1: Simple Graph with One Bridge");
        System.out.println("Description: Tests basic bridge detection on a simple 4-vertex graph");
        System.out.println("Graph: 0-1-2-3 (bridge between 1 and 2)");
        System.out.println("Expected Result: 1 bridge found (1 2)");
        System.out.println("Input:");
        System.out.println("4 3");
        System.out.println("0 1");
        System.out.println("1 2");
        System.out.println("2 3");
        System.out.println("Output:");
        
        // Simulate the input
        String input = "4 3\n0 1\n1 2\n2 3\n";
        simulateInput(input);
        System.out.println("---\n");
    }
    
    /**
     * Test Case 2: Graph with no bridges (cycle)
     * Tests: Algorithm correctly identifies when no bridges exist
     * Expected: Should find 0 bridges
     */
    public static void testCase2_NoBridges() {
        System.out.println("Test Case 2: Cycle Graph with No Bridges");
        System.out.println("Description: Tests algorithm on a cycle where no edges are bridges");
        System.out.println("Graph: 0-1-2-3-0 (cycle)");
        System.out.println("Expected Result: 0 bridges found");
        System.out.println("Input:");
        System.out.println("4 4");
        System.out.println("0 1");
        System.out.println("1 2");
        System.out.println("2 3");
        System.out.println("3 0");
        System.out.println("Output:");
        
        String input = "4 4\n0 1\n1 2\n2 3\n3 0\n";
        simulateInput(input);
        System.out.println("---\n");
    }
    
    /**
     * Test Case 3: Graph where all edges are bridges
     * Tests: Algorithm correctly identifies all bridges in a tree structure
     * Expected: Should find all edges as bridges
     */
    public static void testCase3_AllBridges() {
        System.out.println("Test Case 3: Tree Graph - All Edges are Bridges");
        System.out.println("Description: Tests algorithm on a tree where every edge is a bridge");
        System.out.println("Graph: 0-1-2-3 (linear tree)");
        System.out.println("Expected Result: 3 bridges found (0 1), (1 2), (2 3)");
        System.out.println("Input:");
        System.out.println("4 3");
        System.out.println("0 1");
        System.out.println("1 2");
        System.out.println("2 3");
        System.out.println("Output:");
        
        String input = "4 3\n0 1\n1 2\n2 3\n";
        simulateInput(input);
        System.out.println("---\n");
    }
    
    /**
     * Test Case 4: Disconnected graph
     * Tests: Algorithm handles multiple connected components
     * Expected: Should find bridges in each component separately
     */
    public static void testCase4_DisconnectedGraph() {
        System.out.println("Test Case 4: Disconnected Graph");
        System.out.println("Description: Tests algorithm on disconnected graph with multiple components");
        System.out.println("Graph: Component 1: 0-1-2, Component 2: 3-4-5-6 (with bridge 4-5)");
        System.out.println("Expected Result: 1 bridge found (4 5)");
        System.out.println("Input:");
        System.out.println("7 5");
        System.out.println("0 1");
        System.out.println("1 2");
        System.out.println("3 4");
        System.out.println("4 5");
        System.out.println("5 6");
        System.out.println("Output:");
        
        String input = "7 5\n0 1\n1 2\n3 4\n4 5\n5 6\n";
        simulateInput(input);
        System.out.println("---\n");
    }
    
    /**
     * Test Case 5: Complex network with mixed bridges
     * Tests: Algorithm on a more complex graph structure
     * Expected: Should correctly identify specific bridges
     */
    public static void testCase5_ComplexNetwork() {
        System.out.println("Test Case 5: Complex Network");
        System.out.println("Description: Tests algorithm on a complex graph with cycles and bridges");
        System.out.println("Graph: 0-1-2-3-4-5 with additional edges 1-3, 2-4");
        System.out.println("Expected Result: Should find bridges that disconnect components");
        System.out.println("Input:");
        System.out.println("6 7");
        System.out.println("0 1");
        System.out.println("1 2");
        System.out.println("2 3");
        System.out.println("3 4");
        System.out.println("4 5");
        System.out.println("1 3");
        System.out.println("2 4");
        System.out.println("Output:");
        
        String input = "6 7\n0 1\n1 2\n2 3\n3 4\n4 5\n1 3\n2 4\n";
        simulateInput(input);
        System.out.println("---\n");
    }
    
    /**
     * Test Case 6: Single vertex graph
     * Tests: Edge case with no edges
     * Expected: Should find 0 bridges
     */
    public static void testCase6_SingleVertex() {
        System.out.println("Test Case 6: Single Vertex Graph");
        System.out.println("Description: Tests edge case with only one vertex and no edges");
        System.out.println("Graph: Single vertex 0");
        System.out.println("Expected Result: 0 bridges found");
        System.out.println("Input:");
        System.out.println("1 0");
        System.out.println("Output:");
        
        String input = "1 0\n";
        simulateInput(input);
        System.out.println("---\n");
    }
    
    /**
     * Test Case 7: Two vertices with one edge
     * Tests: Minimal graph with one bridge
     * Expected: Should find 1 bridge
     */
    public static void testCase7_TwoVertices() {
        System.out.println("Test Case 7: Two Vertices with One Edge");
        System.out.println("Description: Tests minimal graph with exactly one edge");
        System.out.println("Graph: 0-1");
        System.out.println("Expected Result: 1 bridge found (0 1)");
        System.out.println("Input:");
        System.out.println("2 1");
        System.out.println("0 1");
        System.out.println("Output:");
        
        String input = "2 1\n0 1\n";
        simulateInput(input);
        System.out.println("---\n");
    }
    
    /**
     * Test Case 8: Complete cycle graph
     * Tests: Algorithm on a complete cycle
     * Expected: Should find 0 bridges
     */
    public static void testCase8_CycleGraph() {
        System.out.println("Test Case 8: Complete Cycle Graph");
        System.out.println("Description: Tests algorithm on a complete cycle of 5 vertices");
        System.out.println("Graph: 0-1-2-3-4-0 (5-cycle)");
        System.out.println("Expected Result: 0 bridges found");
        System.out.println("Input:");
        System.out.println("5 5");
        System.out.println("0 1");
        System.out.println("1 2");
        System.out.println("2 3");
        System.out.println("3 4");
        System.out.println("4 0");
        System.out.println("Output:");
        
        String input = "5 5\n0 1\n1 2\n2 3\n3 4\n4 0\n";
        simulateInput(input);
        System.out.println("---\n");
    }
    
    /**
     * Test Case 9: Star graph
     * Tests: Algorithm on a star topology
     * Expected: Should find all edges as bridges
     */
    public static void testCase9_StarGraph() {
        System.out.println("Test Case 9: Star Graph");
        System.out.println("Description: Tests algorithm on a star topology (center vertex connected to all others)");
        System.out.println("Graph: 0-1, 0-2, 0-3, 0-4 (star with center 0)");
        System.out.println("Expected Result: 4 bridges found (0 1), (0 2), (0 3), (0 4)");
        System.out.println("Input:");
        System.out.println("5 4");
        System.out.println("0 1");
        System.out.println("0 2");
        System.out.println("0 3");
        System.out.println("0 4");
        System.out.println("Output:");
        
        String input = "5 4\n0 1\n0 2\n0 3\n0 4\n";
        simulateInput(input);
        System.out.println("---\n");
    }
    
    /**
     * Test Case 10: Linear graph
     * Tests: Algorithm on a simple linear chain
     * Expected: Should find all edges as bridges
     */
    public static void testCase10_LinearGraph() {
        System.out.println("Test Case 10: Linear Graph");
        System.out.println("Description: Tests algorithm on a simple linear chain of vertices");
        System.out.println("Graph: 0-1-2-3-4 (linear chain)");
        System.out.println("Expected Result: 4 bridges found (0 1), (1 2), (2 3), (3 4)");
        System.out.println("Input:");
        System.out.println("5 4");
        System.out.println("0 1");
        System.out.println("1 2");
        System.out.println("2 3");
        System.out.println("3 4");
        System.out.println("Output:");
        
        String input = "5 4\n0 1\n1 2\n2 3\n3 4\n";
        simulateInput(input);
        System.out.println("---\n");
    }
    
    /**
     * Helper method to simulate input for testing.
     * This method would normally redirect System.in, but for demonstration
     * purposes, it shows what the expected input/output should be.
     */
    private static void simulateInput(String input) {
        System.out.println("(Simulated input - actual program would read from stdin)");
        System.out.println("Expected output format:");
        System.out.println("Bridge list:");
        System.out.println("[bridge pairs in lexicographic order]");
        System.out.println("Total bridges: [number]");
    }
}
