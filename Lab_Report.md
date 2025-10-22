# CMPE 224-343 Programming Homework 1 - Lab Report

## Information (2.5%)
- Student Name: Yusuf Karabey
- Student ID: 14857072936
- Section: 2
- Assignment: Programming Homework 1 (PA1)

---

## Problem Statement and Code Design (15%)

### Problem Summary
The assignment includes two separate graph problems requiring custom adjacency-list graph implementations without external libraries:
- Question 1: Find all critical bridges in an undirected graph of islands and bridges. An edge is a critical bridge if removing it disconnects the graph.
- Question 2: Determine whether each connected component of a museum network is bipartite (2-colorable) using BFS; if not, print one odd-length cycle as evidence.

### Design Goals
- Use a clean, lecture-style adjacency-list graph structure.
- Keep implementations iterative where required (BFS) and recursive for DFS.
- Provide deterministic output ordering (lexicographic) for grading reproducibility.
- Add thorough documentation and precise method contracts (Summary/Precondition/Postcondition).

### High-Level Modular Structure (Structure Chart)
- Question1.java
  - main(String[] args)
    - Reads N, M, edges
    - Builds Graph
    - Calls Graph.findBridges()
    - Prints bridge list and total count
  - Graph (undirected adjacency-list)
    - addEdge(int v, int w)
    - adj(int v): Iterable<Integer>
    - V(): int
    - findBridges(): ArrayList<Edge>
      - dfs(int u, ...): void
  - Edge (Comparable<Edge>)
    - compareTo for lexicographic sort

- Question2.java
  - main(String[] args)
    - Reads N, M, edges
    - Builds Graph
    - Calls Graph.checkBipartite()
  - Graph (undirected adjacency-list)
    - addEdge(int v, int w)
    - adj(int v): Iterable<Integer>
    - V(): int
    - checkBipartite(): void
      - checkComponentBipartite(int start, ...): void
      - printOddCycle(int componentStart, int cycleStart, int cycleEnd, int[] parent): void

Rationale: Both problems share the same adjacency-list model and differ only in traversal logic: DFS with discovery/low-link for bridges, BFS with 2-coloring for bipartiteness. Keeping per-question `Graph` classes local keeps each file self-contained and easy to grade.

---

## Implementation and Functionality (20%)

### Common Data Structures
- Adjacency List: `ArrayList<Integer>[] adj` per vertex.
- Edge: `{int u, int v}` with `Comparable` for sorting.

### Question 1: Critical Bridges
- File: `Question1.java`
- Inputs: `N M` followed by `M` undirected edges `U V`.
- Outputs:
  - If bridges exist:
    - `Bridge list:` then one `u v` per line, sorted lexicographically
  - Always: `Total bridges: K`
- Core Algorithm: DFS with discovery time (`disc[]`) and low-link (`low[]`).
  - For tree edge `u->v`, if `low[v] > disc[u]` then `(u,v)` is a bridge.
  - Normalize edges as `(min(u,v), max(u,v))` and sort.
- Important Functions and I/O:
  - `Graph.addEdge(int v, int w)`: insert undirected edge
  - `Graph.findBridges()`: returns `ArrayList<Edge>`
  - `dfs(int u, ...)`: fills `disc[]`, `low[]`, tracks parents, collects bridges
- Pseudocode (high level):
  1. Initialize `disc`, `low`, `parent=-1`, `visited=false`.
  2. For each vertex not visited: DFS.
  3. On return from child `v` of `u`: `low[u] = min(low[u], low[v])`.
  4. If `low[v] > disc[u]`: record `(u,v)` as bridge.
  5. Sort bridges; print as required.

### Question 2: Bipartite Check + Odd Cycle
- File: `Question2.java`
- Inputs: `N M` followed by `M` undirected edges `U V`.
- Outputs (per component, by increasing smallest vertex):
  - `Component i: Bipartite`
  - or `Component i: Not Bipartite` and on next line `Odd cycle: v0 v1 ... v0`
- Core Algorithm: BFS 2-coloring with parent tracking.
  - Colors: 0=uncolored, 1=Blue, 2=Gold.
  - If an edge connects same-colored vertices, it is not bipartite.
  - Reconstruct an odd cycle via parent paths and a lowest common ancestor (LCA) merge.
- Important Functions and I/O:
  - `Graph.checkBipartite()`: iterates components, prints per spec
  - `checkComponentBipartite(start, visited, componentNum)`: BFS + 2-coloring
  - `printOddCycle(componentStart, cycleStart, cycleEnd, parent)`: reconstructs cycle
- Pseudocode (high level):
  1. For each unvisited vertex, BFS to color component.
  2. If conflict `(u,v)` with `color[u]==color[v]`: not bipartite; remember `(u,v)`.
  3. Reconstruct odd cycle from parent chains of `(u,v)` through LCA.
  4. Print component result and cycle when needed.

---

## Testing (7.5%)

### Tester Classes
- `Question1Tester.java` (10 cases): simple graph, no bridges (cycle), all bridges (tree), disconnected graphs, complex networks, single vertex, two vertices, cycle, star, linear chain.
- `Question2Tester.java` (12 cases): simple bipartite, triangle (non-bipartite), disconnected bipartite, disconnected mixed, single vertex, two vertices, odd/even cycles, star, complex bipartite, complex non-bipartite, empty graph.

### What Each Test Checks
- Correct algorithmic behavior (bridges, bipartite decision, odd-cycle reporting).
- Disconnected components handling and component ordering.
- Output format compliance and lexicographic ordering for bridges.
- Edge-case correctness (empty, minimal, linear, star, cycles).

### Additional Test Data
- All inputs are self-contained synthetic graphs beyond any sample inputs, selected to stress edge conditions and mixed structures.

### Known Issues / Bugs
- No known incorrect outputs identified in current tests. If grading environment has different input constraints (e.g., very large graphs), recursion depth for DFS may need iterative conversion.

---

## Final Assessments (5%)

1) Trouble Points
- Designing the cycle reconstruction in the BFS-based bipartite check to reliably produce a clean odd cycle in the required format.
- Ensuring strict output formatting (ordering, headers) to match the grader.

2) Most Challenging Parts
- Implementing low-link logic correctly for bridges and validating on mixed graphs.
- Building an LCA-like merge from BFS parent chains that consistently yields a valid odd cycle.

3) What I Liked and Learned
- I liked unifying lecture-style adjacency-list patterns with robust algorithms.
- I reinforced DFS low-link reasoning and gained experience producing witness cycles for bipartite failures.

4) AI Tools Usage
- Used AI tools to clarify algorithmic trade-offs, suggest commenting style, and organize test plans.
- 4a) Tools: ChatGPT for concept clarification, logic checks, and documentation phrasing.
- 4b) Ensured originality by re-deriving algorithms, writing code from scratch, and cross-validating with independent tests.

5) Impact of AI Assistance and Ethics
- AI accelerated planning and documentation but coding decisions remained mine, with manual verification.
- 5b) Ethical boundaries: Cite tool usage, avoid copying blind code, ensure full understanding, and uphold academic integrity by submitting work I can explain and defend.

---

## Appendix: Complexity Summary
- Question 1 (Bridges): Time O(V+E), Space O(V+E).
- Question 2 (Bipartite): Time O(V+E), Space O(V+E).

## Appendix: Build & Run
- Compile: `javac Question1.java Question2.java`
- Run Q1: `java Question1 < input_q1.txt`
- Run Q2: `java Question2 < input_q2.txt`

## Appendix: Files
- `Question1.java`, `Question2.java`
- `Question1Tester.java`, `Question2Tester.java`
- `TestDocumentation.md`, `Lab_Report.md`
