# Test Documentation - CMPE 224-343 Programming Assignment 1

## Overview
This document describes the comprehensive test cases created for both Question 1 (Critical Bridges) and Question 2 (Museum Bipartite Check). Each test case is designed to verify specific aspects of the algorithms and ensure correctness under various scenarios.

---

## Question 1 - Critical Bridges Tester

### Test Case Summary
The Question1Tester class contains **10 comprehensive test cases** that cover:

1. **Basic functionality testing**
2. **Edge cases and boundary conditions**
3. **Complex graph structures**
4. **Disconnected graphs**
5. **Performance scenarios**

### Detailed Test Cases

#### Test Case 1: Simple Graph with One Bridge
- **Purpose**: Tests basic bridge detection functionality
- **Graph**: 0-1-2-3 (linear with bridge between 1 and 2)
- **Expected**: 1 bridge found (1 2)
- **What it checks**: Core DFS bridge detection algorithm

#### Test Case 2: Cycle Graph with No Bridges
- **Purpose**: Tests algorithm correctly identifies when no bridges exist
- **Graph**: 0-1-2-3-0 (4-cycle)
- **Expected**: 0 bridges found
- **What it checks**: Algorithm doesn't find false bridges in cycles

#### Test Case 3: Tree Graph - All Edges are Bridges
- **Purpose**: Tests algorithm on tree structure where every edge is critical
- **Graph**: 0-1-2-3 (linear tree)
- **Expected**: 3 bridges found (0 1), (1 2), (2 3)
- **What it checks**: Correct identification of all bridges in trees

#### Test Case 4: Disconnected Graph
- **Purpose**: Tests algorithm handles multiple connected components
- **Graph**: Two separate components with bridges
- **Expected**: Bridges found in each component separately
- **What it checks**: DFS traversal from multiple starting points

#### Test Case 5: Complex Network
- **Purpose**: Tests algorithm on complex graph with mixed structures
- **Graph**: Graph with cycles and bridges
- **Expected**: Correct identification of specific bridges
- **What it checks**: Algorithm accuracy on complex structures

#### Test Case 6: Single Vertex Graph
- **Purpose**: Tests edge case with no edges
- **Graph**: Single vertex 0
- **Expected**: 0 bridges found
- **What it checks**: Handling of minimal graphs

#### Test Case 7: Two Vertices with One Edge
- **Purpose**: Tests minimal graph with one bridge
- **Graph**: 0-1
- **Expected**: 1 bridge found (0 1)
- **What it checks**: Minimal bridge detection

#### Test Case 8: Complete Cycle Graph
- **Purpose**: Tests algorithm on complete cycle
- **Graph**: 0-1-2-3-4-0 (5-cycle)
- **Expected**: 0 bridges found
- **What it checks**: No false positives in cycles

#### Test Case 9: Star Graph
- **Purpose**: Tests algorithm on star topology
- **Graph**: Center vertex connected to all others
- **Expected**: All edges are bridges
- **What it checks**: Star topology bridge detection

#### Test Case 10: Linear Graph
- **Purpose**: Tests algorithm on simple linear chain
- **Graph**: 0-1-2-3-4 (linear chain)
- **Expected**: All edges are bridges
- **What it checks**: Linear structure bridge detection

---

## Question 2 - Museum Bipartite Check Tester

### Test Case Summary
The Question2Tester class contains **12 comprehensive test cases** that cover:

1. **Bipartite graph detection**
2. **Non-bipartite graph detection**
3. **Odd cycle detection**
4. **Disconnected components**
5. **Edge cases and boundary conditions**

### Detailed Test Cases

#### Test Case 1: Simple Bipartite Graph
- **Purpose**: Tests basic bipartite detection functionality
- **Graph**: 0-1-2-3 (can be colored as Blue-Gold-Blue-Gold)
- **Expected**: Component 1: Bipartite
- **What it checks**: Core BFS bipartite checking algorithm

#### Test Case 2: Non-Bipartite Graph (Triangle)
- **Purpose**: Tests algorithm correctly identifies non-bipartite graphs
- **Graph**: 0-1-2-0 (triangle)
- **Expected**: Component 1: Not Bipartite + Odd cycle
- **What it checks**: Odd cycle detection and reporting

#### Test Case 3: Disconnected Bipartite Graphs
- **Purpose**: Tests algorithm handles multiple bipartite components
- **Graph**: Two separate bipartite components
- **Expected**: Both components identified as bipartite
- **What it checks**: Multiple component processing

#### Test Case 4: Disconnected Mixed Components
- **Purpose**: Tests algorithm handles mixed components correctly
- **Graph**: One bipartite, one non-bipartite component
- **Expected**: Correct identification of each component type
- **What it checks**: Mixed component handling

#### Test Case 5: Single Vertex Graph
- **Purpose**: Tests edge case with no edges
- **Graph**: Single vertex 0
- **Expected**: Component 1: Bipartite (trivially)
- **What it checks**: Minimal graph handling

#### Test Case 6: Two Vertices with One Edge
- **Purpose**: Tests minimal bipartite graph
- **Graph**: 0-1
- **Expected**: Component 1: Bipartite
- **What it checks**: Minimal bipartite detection

#### Test Case 7: Odd-Length Cycle (5-cycle)
- **Purpose**: Tests algorithm on odd cycle
- **Graph**: 0-1-2-3-4-0 (5-cycle)
- **Expected**: Component 1: Not Bipartite + Odd cycle
- **What it checks**: Odd cycle detection

#### Test Case 8: Even-Length Cycle (4-cycle)
- **Purpose**: Tests algorithm on even cycle
- **Graph**: 0-1-2-3-0 (4-cycle)
- **Expected**: Component 1: Bipartite
- **What it checks**: Even cycle bipartite detection

#### Test Case 9: Star Graph
- **Purpose**: Tests algorithm on star topology
- **Graph**: Center vertex connected to all others
- **Expected**: Component 1: Bipartite
- **What it checks**: Star topology bipartite detection

#### Test Case 10: Complex Bipartite Graph
- **Purpose**: Tests algorithm on complex bipartite structure
- **Graph**: Complex bipartite graph with multiple connections
- **Expected**: Component 1: Bipartite
- **What it checks**: Complex bipartite detection

#### Test Case 11: Complex Non-Bipartite Graph
- **Purpose**: Tests algorithm on complex non-bipartite structure
- **Graph**: Graph with odd cycle embedded in larger structure
- **Expected**: Component 1: Not Bipartite + Odd cycle
- **What it checks**: Complex non-bipartite detection

#### Test Case 12: Empty Graph
- **Purpose**: Tests edge case with no vertices
- **Graph**: No vertices
- **Expected**: No output (or handle gracefully)
- **What it checks**: Empty graph handling

---

## Test Coverage Analysis

### Algorithmic Coverage
- **DFS Bridge Detection**: All test cases verify correct bridge identification
- **BFS Bipartite Checking**: All test cases verify correct bipartite detection
- **Cycle Detection**: Tests verify both odd and even cycle handling
- **Component Processing**: Tests verify disconnected graph handling

### Edge Case Coverage
- **Empty graphs**: Tested with 0 vertices
- **Minimal graphs**: Tested with 1-2 vertices
- **Single edges**: Tested with minimal connectivity
- **Complete graphs**: Tested with maximum connectivity

### Performance Coverage
- **Small graphs**: 1-5 vertices
- **Medium graphs**: 6-10 vertices
- **Complex structures**: Mixed topologies
- **Disconnected graphs**: Multiple components

### Output Format Coverage
- **Bridge list formatting**: Lexicographic ordering
- **Component numbering**: Sequential component identification
- **Cycle reporting**: Proper odd cycle format
- **Bipartite reporting**: Correct bipartite/non-bipartite identification

---

## Bug Detection Capabilities

### Question 1 Potential Bugs
1. **False bridge detection**: Tests with cycles should find 0 bridges
2. **Missing bridges**: Tests with trees should find all edges as bridges
3. **Incorrect ordering**: Bridges should be in lexicographic order
4. **Component handling**: Disconnected graphs should process all components

### Question 2 Potential Bugs
1. **False bipartite detection**: Odd cycles should be detected as non-bipartite
2. **Missing odd cycles**: Non-bipartite graphs should report odd cycles
3. **Component numbering**: Components should be numbered by smallest vertex ID
4. **Cycle format**: Odd cycles should start and end with same vertex

---

## Usage Instructions

### Running Question 1 Tests
```bash
javac Question1Tester.java
java Question1Tester
```

### Running Question 2 Tests
```bash
javac Question2Tester.java
java Question2Tester
```

### Manual Testing
Each test case provides:
- Input format
- Expected output
- Description of what is being tested
- Graph structure explanation

### Integration with Main Programs
The test cases can be used to verify the main Question1.java and Question2.java programs by:
1. Running the test cases to understand expected behavior
2. Manually inputting test data into the main programs
3. Comparing outputs with expected results
4. Identifying any discrepancies or bugs

---

## Conclusion

These comprehensive test suites ensure that both algorithms are thoroughly tested under various scenarios, including edge cases, complex structures, and boundary conditions. The tests provide clear documentation of expected behavior and help identify potential bugs in the implementation.
