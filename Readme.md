# CMPE224 / 343 - PROGRAMMING HOMEWORK 1 (FALL 2025)

---

## SECTION 1: GENERAL RULES AND TIMELINE

**Deadline:**  
The final submission deadline for the assignment is **Sunday, October 26, 2025, at 23:55.**

**Group Work:**  
You are allowed to complete this assignment in groups of **only 2 people.**  
If you choose to work with a partner, both names must be added to the Excel file shared on LMS by **Monday, October 13, at 23:59.**  
No names can be added after this deadline — otherwise, you must complete the assignment individually.

**Methods for Asking Questions:**  
Questions related to the homework will only be accepted via the following two methods:

1. **Moodle Forum:** The "HW Question-and-Answer (Q&A) Forum" on Moodle.  
2. **Recitation Hours:** Two Q&A sessions will be held via Zoom:
   - **Friday, October 17, 18:00–19:00**
   - **Friday, October 24, 18:00–19:00**

Additionally, the **course tutors** (Alperen Karadağ, Aysel Arpacı, Mert Temür) can assist during their office hours.  
You are expected to **read the entire homework document carefully** before asking questions.

**Grader:**  
The assignment will be graded by **TA Deniz Merve Uzun.**

---

## SECTION 2: PROGRAMMING TASK – CORE REQUIREMENTS

- You are required to solve **two programming problems.**  
- You must **design and implement your own graph data structure** using adjacency lists, inspired by your textbook.

**Restrictions:**  
- You are **not allowed** to use any external libraries or `.jar` files.  
- Any solution **not using a graph data structure** will not be evaluated.  

**Method Names:**  
- You **cannot modify** the given method names.  
- However, you may add additional **data members** or **member functions** if necessary.

**Class Names:**  
- Class names **must match exactly** as given in the homework description.

---

## SECTION 3: QUESTION 1 (25 POINTS) – CRITICAL BRIDGES

**Scenario:**  
You are analyzing a network of **sea bridges** (two-way routes) that connect **islands** (city nodes) in an archipelago nation.  

**Objective:**  
Identify all **critical bridges** — bridges whose failure or closure would disconnect parts of the country.

**Tasks:**
1. Implement a program that finds all critical bridges in the network.  
2. Print each critical bridge as a pair `(u, v)` in **lexicographical order**.  
3. Finally, print the total number of critical bridges found.

**Input Format:**
N M
U V
U V
...

markdown
Copy code
- `N`: total number of islands (vertices, labeled 0..N−1)  
- `M`: total number of bridges (edges)  
- Each of the next `M` lines represents a **two-way bridge** between `U` and `V`.  
- No parallel bridges or self-loops exist.

**Output Format:**
Bridge list:
u v
u v
...
Total bridges: K

markdown
Copy code
- Pairs must be listed **lexicographically** (sorted by `u`, then `v`).  
- If there are no bridges, print only:
Total bridges: 0

pgsql
Copy code

---

## SECTION 4: QUESTION 2 (25 POINTS) – MUSEUMS (BIPARTITE CHECK)

**Scenario:**  
You are managing pedestrian flow between **museums** connected by **corridors** in a district.  
Each museum is a vertex, and each corridor is an undirected edge.

**Objective:**  
Determine whether the graph can be divided into two groups — **"Blue"** and **"Gold"** — such that every corridor connects a Blue museum to a Gold museum.  
This is equivalent to checking if the graph is **2-colorable (Bipartite).**

**Tasks:**
1. Detect all **connected subnetworks (components)** in the graph.  
2. For each component, check if it is **Bipartite** using **Breadth-First Search (BFS)**.  
3. If a component is **not Bipartite**, print one **odd-length cycle** found during BFS as proof.

**Input Format:**
N M
U V
U V
...

markdown
Copy code
- `N`: total number of museums (vertices, labeled 0..N−1)  
- `M`: total number of corridors (edges)  
- Each of the next `M` lines represents a corridor between `U` and `V`.  
- The graph may be **disconnected** (contain multiple components).

**Output Format:**
For each component (processed in increasing order of smallest vertex ID):

If Bipartite:
Component i: Bipartite

yaml
Copy code
If not Bipartite:
Component i: Not Bipartite
Odd cycle: v0 v1 v2 ... v0

markdown
Copy code
(The cycle must start and end at the same vertex.)

---

## SECTION 5: CODING STANDARDS AND COMMENTING

**Documentation:**  
Your Java source code must be **well-documented**, as this is part of your grade.

**File Header Information:**  
At the beginning of every Java file, include a header block with your ID, name, section, and assignment number.  
(An example format is given in the homework document.)

**Function Comments:**  
Each function must include a comment header describing:
- **Summary:** What the function does  
- **Precondition:** What must be true before it runs  
- **Postcondition:** What is guaranteed after it runs  

**Indentation:**  
Your code must be properly indented and formatted for readability.

---

## SECTION 6: REPORTING (PA REPORT FORMAT)

You must prepare a **maximum 3-page PDF report** in digital format (not handwritten).  
The report must include the following sections, in this order:

### 1. INFORMATION (2.5%)
- Student ID, Name, Section, Assignment Number

### 2. PROBLEM STATEMENT AND CODE DESIGN (15%)
- Briefly summarize the problem and your approach.  
- Include a **structure chart** (e.g., created in PowerPoint) showing your program’s modular design.

### 3. IMPLEMENTATION AND FUNCTIONALITY (20%)
- Explain each sub-module (program).  
- List each function’s **input/output parameters** (name and type).  
- Include the **pseudocode algorithm** used for each.

### 4. TESTING (7.5%)
- Provide a **tester class** that demonstrates key test cases.  
- Include both given and **newly created test data.**  
- Explain what each test verifies.  
- If any tests fail, explain the reason.

### 5. FINAL ASSESSMENTS (5%)
Answer the following reflective questions:

1. What were the trouble points in completing this assignment?  
2. Which parts were the most challenging for you?  
3. What did you like about this assignment? What did you learn?  
4. Did you use any **AI tools** (e.g., ChatGPT, Gemini, etc.)?  
   - If yes, specify which and how they were used (e.g., concept clarification, debugging, commenting).  
   - Explain how you ensured your submission represents your **own understanding**.  
5. How did AI assistance (if used) affect your learning process?  
   - What are the **ethical boundaries** of AI usage in academic work?

---

## SECTION 7: SUBMISSION AND GRADING

**Submission Method:**
1. Upload your **Java code** to **VPL on LMS.**  
   > Code not uploaded to VPL will not be graded.  
2. Upload your **PDF Report** to the designated submission area on LMS.  
3. **No hardcopy** submission is required.

**Late Submission:**  
Each late day results in a **20-point deduction.**

---

### GRADING DISTRIBUTION

#### 🔹 CODES (50%)
- Question 1: 25%  
- Question 2: 25%  
Breakdown:
- 15% → VPL (visible test cases)  
- 15% → Hidden test cases  
- 20% → Approach to the problem  

#### 🔹 REPORT (50%)
- Question 1: 25%  
- Question 2: 25%  
Breakdown:
- 2.5% → Information  
- 15% → Problem/Design  
- 20% → Implementation  
- 7.5% → Testing  
- 5% → Final Assessment  

---

## ADDITIONAL NOTES

- **Read the homework PDF completely** before starting.  
- **Ask questions** only through Moodle Q&A or Zoom sessions.  
- Implement your **own Graph class** using adjacency lists.  
- Follow **commenting and indentation rules strictly.**  
- Submissions not following **file name, class name, or method name conventions** will lose points.

---
