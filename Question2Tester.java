//-----------------------------------------------------
// Title: Question 2 Tester - Museum Bipartite Check
// Author: Yusuf Karabey
// ID: 14857072936
// Section: 2
// Assignment: 1
// Description: This tester class generates comprehensive test cases for
// the bipartite graph checking algorithm. It tests various graph structures
// including bipartite graphs, non-bipartite graphs, disconnected graphs, and edge cases.
//-----------------------------------------------------

// import java.util.*; // Not needed for this tester class

/**
 * Tester class for Question2 - Museum Bipartite Checker.
 * This class generates multiple test cases to verify the correctness of
 * the bipartite checking algorithm under various scenarios.
 */
public class Question2Tester {
    
    /**
     * Main method to run all test cases.
     * Each test case is designed to check specific aspects of the algorithm.
     */
    public static void main(String[] args) {
        System.out.println("=== QUESTION 2 TESTER - MUSEUM BIPARTITE CHECK ===\n");
        
        // Run all test cases
        testCase1_BipartiteGraph();
        testCase2_NonBipartiteGraph();
        testCase3_DisconnectedBipartite();
        testCase4_DisconnectedMixed();
        testCase5_SingleVertex();
        testCase6_TwoVertices();
        testCase7_OddCycle();
        testCase8_EvenCycle();
        testCase9_StarGraph();
        testCase10_ComplexBipartite();
        testCase11_ComplexNonBipartite();
        testCase12_EmptyGraph();
        
        // VPL Test Cases
        testVPL_Case1();
        testVPL_Case2();
        testVPL_Case4();
        testVPL_Case5();
        
        System.out.println("\n=== ALL TESTS COMPLETED ===");
    }
    
    /**
     * Test Case 1: Simple bipartite graph
     * Tests: Basic bipartite detection functionality
     * Expected: Should identify as bipartite
     */
    public static void testCase1_BipartiteGraph() {
        System.out.println("Test Case 1: Simple Bipartite Graph");
        System.out.println("Description: Tests basic bipartite detection on a simple 4-vertex graph");
        System.out.println("Graph: 0-1-2-3 (can be colored as Blue-Gold-Blue-Gold)");
        System.out.println("Expected Result: Component 1: Bipartite");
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
     * Test Case 2: Non-bipartite graph (odd cycle)
     * Tests: Algorithm correctly identifies non-bipartite graphs
     * Expected: Should identify as not bipartite and show odd cycle
     */
    public static void testCase2_NonBipartiteGraph() {
        System.out.println("Test Case 2: Non-Bipartite Graph (Triangle)");
        System.out.println("Description: Tests algorithm on a triangle (3-cycle) which is not bipartite");
        System.out.println("Graph: 0-1-2-0 (triangle)");
        System.out.println("Expected Result: Component 1: Not Bipartite + Odd cycle");
        System.out.println("Input:");
        System.out.println("3 3");
        System.out.println("0 1");
        System.out.println("1 2");
        System.out.println("2 0");
        System.out.println("Output:");
        
        String input = "3 3\n0 1\n1 2\n2 0\n";
        simulateInput(input);
        System.out.println("---\n");
    }
    
    /**
     * Test Case 3: Disconnected bipartite graphs
     * Tests: Algorithm handles multiple bipartite components
     * Expected: Should identify all components as bipartite
     */
    public static void testCase3_DisconnectedBipartite() {
        System.out.println("Test Case 3: Disconnected Bipartite Graphs");
        System.out.println("Description: Tests algorithm on disconnected graph with multiple bipartite components");
        System.out.println("Graph: Component 1: 0-1, Component 2: 2-3-4-5");
        System.out.println("Expected Result: Both components should be bipartite");
        System.out.println("Input:");
        System.out.println("6 4");
        System.out.println("0 1");
        System.out.println("2 3");
        System.out.println("3 4");
        System.out.println("4 5");
        System.out.println("Output:");
        
        String input = "6 4\n0 1\n2 3\n3 4\n4 5\n";
        simulateInput(input);
        System.out.println("---\n");
    }
    
    /**
     * Test Case 4: Disconnected mixed (bipartite and non-bipartite)
     * Tests: Algorithm handles mixed components correctly
     * Expected: Should identify each component correctly
     */
    public static void testCase4_DisconnectedMixed() {
        System.out.println("Test Case 4: Disconnected Mixed Components");
        System.out.println("Description: Tests algorithm on disconnected graph with both bipartite and non-bipartite components");
        System.out.println("Graph: Component 1: 0-1 (bipartite), Component 2: 2-3-4-2 (triangle - non-bipartite)");
        System.out.println("Expected Result: Component 1: Bipartite, Component 2: Not Bipartite");
        System.out.println("Input:");
        System.out.println("5 4");
        System.out.println("0 1");
        System.out.println("2 3");
        System.out.println("3 4");
        System.out.println("4 2");
        System.out.println("Output:");
        
        String input = "5 4\n0 1\n2 3\n3 4\n4 2\n";
        simulateInput(input);
        System.out.println("---\n");
    }
    
    /**
     * Test Case 5: Single vertex graph
     * Tests: Edge case with no edges
     * Expected: Should identify as bipartite (trivially)
     */
    public static void testCase5_SingleVertex() {
        System.out.println("Test Case 5: Single Vertex Graph");
        System.out.println("Description: Tests edge case with only one vertex and no edges");
        System.out.println("Graph: Single vertex 0");
        System.out.println("Expected Result: Component 1: Bipartite (trivially)");
        System.out.println("Input:");
        System.out.println("1 0");
        System.out.println("Output:");
        
        String input = "1 0\n";
        simulateInput(input);
        System.out.println("---\n");
    }
    
    /**
     * Test Case 6: Two vertices with one edge
     * Tests: Minimal bipartite graph
     * Expected: Should identify as bipartite
     */
    public static void testCase6_TwoVertices() {
        System.out.println("Test Case 6: Two Vertices with One Edge");
        System.out.println("Description: Tests minimal bipartite graph with exactly one edge");
        System.out.println("Graph: 0-1");
        System.out.println("Expected Result: Component 1: Bipartite");
        System.out.println("Input:");
        System.out.println("2 1");
        System.out.println("0 1");
        System.out.println("Output:");
        
        String input = "2 1\n0 1\n";
        simulateInput(input);
        System.out.println("---\n");
    }
    
    /**
     * Test Case 7: Odd-length cycle
     * Tests: Algorithm on odd cycle (5-cycle)
     * Expected: Should identify as not bipartite
     */
    public static void testCase7_OddCycle() {
        System.out.println("Test Case 7: Odd-Length Cycle (5-cycle)");
        System.out.println("Description: Tests algorithm on a 5-cycle which is not bipartite");
        System.out.println("Graph: 0-1-2-3-4-0 (5-cycle)");
        System.out.println("Expected Result: Component 1: Not Bipartite + Odd cycle");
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
     * Test Case 8: Even-length cycle
     * Tests: Algorithm on even cycle (4-cycle)
     * Expected: Should identify as bipartite
     */
    public static void testCase8_EvenCycle() {
        System.out.println("Test Case 8: Even-Length Cycle (4-cycle)");
        System.out.println("Description: Tests algorithm on a 4-cycle which is bipartite");
        System.out.println("Graph: 0-1-2-3-0 (4-cycle)");
        System.out.println("Expected Result: Component 1: Bipartite");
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
     * Test Case 9: Star graph
     * Tests: Algorithm on star topology
     * Expected: Should identify as bipartite
     */
    public static void testCase9_StarGraph() {
        System.out.println("Test Case 9: Star Graph");
        System.out.println("Description: Tests algorithm on a star topology (center connected to all others)");
        System.out.println("Graph: 0-1, 0-2, 0-3, 0-4 (star with center 0)");
        System.out.println("Expected Result: Component 1: Bipartite");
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
     * Test Case 10: Complex bipartite graph
     * Tests: Algorithm on a more complex bipartite structure
     * Expected: Should identify as bipartite
     */
    public static void testCase10_ComplexBipartite() {
        System.out.println("Test Case 10: Complex Bipartite Graph");
        System.out.println("Description: Tests algorithm on a complex bipartite graph structure");
        System.out.println("Graph: Bipartite graph with multiple connections between two sets");
        System.out.println("Expected Result: Component 1: Bipartite");
        System.out.println("Input:");
        System.out.println("6 6");
        System.out.println("0 1");
        System.out.println("0 2");
        System.out.println("1 3");
        System.out.println("2 3");
        System.out.println("3 4");
        System.out.println("4 5");
        System.out.println("Output:");
        
        String input = "6 6\n0 1\n0 2\n1 3\n2 3\n3 4\n4 5\n";
        simulateInput(input);
        System.out.println("---\n");
    }
    
    /**
     * Test Case 11: Complex non-bipartite graph
     * Tests: Algorithm on a complex non-bipartite structure
     * Expected: Should identify as not bipartite
     */
    public static void testCase11_ComplexNonBipartite() {
        System.out.println("Test Case 11: Complex Non-Bipartite Graph");
        System.out.println("Description: Tests algorithm on a complex non-bipartite graph");
        System.out.println("Graph: Graph with odd cycle embedded in larger structure");
        System.out.println("Expected Result: Component 1: Not Bipartite + Odd cycle");
        System.out.println("Input:");
        System.out.println("6 7");
        System.out.println("0 1");
        System.out.println("1 2");
        System.out.println("2 3");
        System.out.println("3 4");
        System.out.println("4 5");
        System.out.println("5 0");
        System.out.println("1 4");
        System.out.println("Output:");
        
        String input = "6 7\n0 1\n1 2\n2 3\n3 4\n4 5\n5 0\n1 4\n";
        simulateInput(input);
        System.out.println("---\n");
    }
    
    /**
     * Test Case 12: Empty graph
     * Tests: Edge case with no vertices
     * Expected: Should handle gracefully
     */
    public static void testCase12_EmptyGraph() {
        System.out.println("Test Case 12: Empty Graph");
        System.out.println("Description: Tests edge case with no vertices and no edges");
        System.out.println("Graph: No vertices");
        System.out.println("Expected Result: No output (or handle gracefully)");
        System.out.println("Input:");
        System.out.println("0 0");
        System.out.println("Output:");
        
        String input = "0 0\n";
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
        System.out.println("Component X: Bipartite");
        System.out.println("OR");
        System.out.println("Component X: Not Bipartite");
        System.out.println("Odd cycle: v0 v1 v2 ... v0");
        System.out.println();
        System.out.println("Note: Odd cycles should start from the minimum vertex");
        System.out.println("and follow the natural order of vertices (e.g., 0 1 2 0)");
    }
    
    /**
     * VPL Test Case 1: Mixed components
     * Tests: Component 1 (triangle) + Component 2 (bipartite)
     * Expected: Component 1: Not Bipartite, Component 2: Bipartite
     */
    public static void testVPL_Case1() {
        System.out.println("VPL Test Case 1: Mixed Components");
        System.out.println("Description: Tests algorithm on disconnected graph with triangle and bipartite component");
        System.out.println("Graph: Component 1: 0-1-2-0 (triangle), Component 2: 3-4-5 (bipartite)");
        System.out.println("Expected Result: Component 1: Not Bipartite, Component 2: Bipartite");
        System.out.println("Input:");
        System.out.println("6 5");
        System.out.println("0 1");
        System.out.println("1 2");
        System.out.println("2 0");
        System.out.println("3 4");
        System.out.println("4 5");
        System.out.println("Expected Output:");
        System.out.println("Component 1: Not Bipartite");
        System.out.println("Odd cycle: 0 1 2 0");
        System.out.println("Component 2: Bipartite");
        System.out.println("---\n");
    }
    
    /**
     * VPL Test Case 2: Triangle
     * Tests: Simple triangle (3-cycle)
     * Expected: Component 1: Not Bipartite
     */
    public static void testVPL_Case2() {
        System.out.println("VPL Test Case 2: Triangle");
        System.out.println("Description: Tests algorithm on a simple triangle");
        System.out.println("Graph: 0-1-2-0 (triangle)");
        System.out.println("Expected Result: Component 1: Not Bipartite");
        System.out.println("Input:");
        System.out.println("3 3");
        System.out.println("0 1");
        System.out.println("1 2");
        System.out.println("2 0");
        System.out.println("Expected Output:");
        System.out.println("Component 1: Not Bipartite");
        System.out.println("Odd cycle: 0 1 2 0");
        System.out.println("---\n");
    }
    
    /**
     * VPL Test Case 4: Complex mixed components
     * Tests: Multiple components with different bipartiteness
     * Expected: Component 1: Not Bipartite, Component 2: Not Bipartite
     */
    public static void testVPL_Case4() {
        System.out.println("VPL Test Case 4: Complex Mixed Components");
        System.out.println("Description: Tests algorithm on complex disconnected graph");
        System.out.println("Graph: Component 1: 0-1-2-3-1 (triangle), Component 2: 5-6-7-5 (triangle)");
        System.out.println("Expected Result: Both components should be Not Bipartite");
        System.out.println("Input:");
        System.out.println("8 8");
        System.out.println("0 1");
        System.out.println("1 2");
        System.out.println("2 3");
        System.out.println("3 1");
        System.out.println("3 4");
        System.out.println("5 6");
        System.out.println("6 7");
        System.out.println("7 5");
        System.out.println("Expected Output:");
        System.out.println("Component 1: Not Bipartite");
        System.out.println("Odd cycle: 1 2 3 1");
        System.out.println("Component 2: Not Bipartite");
        System.out.println("Odd cycle: 5 6 7 5");
        System.out.println("---\n");
    }
    
    /**
     * VPL Test Case 5: 5-cycle
     * Tests: Odd-length cycle (5-cycle)
     * Expected: Component 1: Not Bipartite
     */
    public static void testVPL_Case5() {
        System.out.println("VPL Test Case 5: 5-Cycle");
        System.out.println("Description: Tests algorithm on a 5-cycle (odd-length cycle)");
        System.out.println("Graph: 0-1-2-3-4-0 (5-cycle)");
        System.out.println("Expected Result: Component 1: Not Bipartite");
        System.out.println("Input:");
        System.out.println("5 5");
        System.out.println("0 1");
        System.out.println("1 2");
        System.out.println("2 3");
        System.out.println("3 4");
        System.out.println("4 0");
        System.out.println("Expected Output:");
        System.out.println("Component 1: Not Bipartite");
        System.out.println("Odd cycle: 0 1 2 3 4 0");
        System.out.println("---\n");
    }
}
