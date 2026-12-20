package com.example.data.local

object SeedComputerInstructor {
    fun notes(): List<StateExamNoteEntity> = listOf(
        StateExamNoteEntity(
            id = "rpsc_ci_1",
            stateName = "Rajasthan",
            examBody = "RPSC Basic Computer Instructor",
            title = "1. Computer Fundamentals, Memory & Logic Gates",
            quickFacts = "Paper-II Core · Binary / Octal / Hex · Boolean Algebra · CPU Architecture",
            keyPoints = "Memory Hierarchy (Fastest → Slowest): CPU Registers → L1/L2/L3 Cache → RAM (SRAM/DRAM) → SSD/HDD → Optical/Magnetic Tape\n" +
                "CPU Buses: Address Bus (Unidirectional), Data Bus (Bidirectional), Control Bus (Bidirectional)\n" +
                "Number Conversions: Group 3 bits for Octal, 4 bits for Hex; 2's complement = 1's complement + 1 (signed range −2ⁿ⁻¹ to +2ⁿ⁻¹−1)\n" +
                "Universal Gates: NAND & NOR can implement any Boolean function; XOR = A'B + AB' (parity & half-adder sum)\n" +
                "De Morgan's Laws: (A·B)' = A' + B'  and  (A+B)' = A'·B' | Full Adder: Sum = A⊕B⊕Cin, Carry = AB + Cin(A⊕B)",
            schemesAndRivers = "Shortcut: SRAM uses flip-flops (faster, used in Cache); DRAM uses capacitors (needs constant refresh, used in main RAM)."
        ),
        StateExamNoteEntity(
            id = "rpsc_ci_2",
            stateName = "Rajasthan",
            examBody = "RPSC Basic Computer Instructor",
            title = "2. Operating Systems & CPU Scheduling",
            quickFacts = "Paper-II Core · Processes · Deadlocks · Paging & Virtual Memory · Linux",
            keyPoints = "Scheduling: FCFS (convoy effect), SJF (minimum avg waiting time, starvation risk), Round Robin (time quantum, preemptive)\n" +
                "4 Coffman Deadlock Conditions: Mutual Exclusion, Hold & Wait, No Preemption, Circular Wait (Banker's Algo avoids deadlock)\n" +
                "Paging avoids external fragmentation (may cause internal fragmentation); Segmentation mirrors logical view (external frag.)\n" +
                "Thrashing: Excessive page swapping when working set exceeds frames | Belady's Anomaly occurs in FIFO page replacement\n" +
                "Key Linux Commands: chmod (permissions), grep (pattern search), ps/top (processes), ls -la, pwd, kill -9",
            schemesAndRivers = "Shortcut: Optimal page replacement has minimum faults; LRU avoids Belady's Anomaly (stack algorithm)."
        ),
        StateExamNoteEntity(
            id = "rpsc_ci_3",
            stateName = "Rajasthan",
            examBody = "RPSC Basic Computer Instructor",
            title = "3. DBMS, Normalization & SQL Queries",
            quickFacts = "Paper-II Core · ER Model · ACID · 1NF → BCNF · Joins & Indexing",
            keyPoints = "Keys: Super Key ⊇ Candidate Key ⊇ Primary Key; Foreign Key enforces Referential Integrity\n" +
                "Normalization: 1NF (atomic values), 2NF (no partial dependency), 3NF (no transitive dep.), BCNF (LHS of every FD is super key)\n" +
                "ACID Properties: Atomicity (all/nothing), Consistency, Isolation (concurrency), Durability (crash survival)\n" +
                "SQL Groups: DDL (CREATE/ALTER/DROP/TRUNCATE), DML (SELECT/INSERT/UPDATE/DELETE), DCL (GRANT/REVOKE), TCL (COMMIT/ROLLBACK)\n" +
                "DELETE removes rows (logged, rollback allowed, WHERE clause); TRUNCATE removes all rows faster; DROP deletes schema",
            schemesAndRivers = "Exam Favorite: B+ Trees store all actual record pointers at leaf nodes linked sequentially — ideal for DB range queries."
        ),
        StateExamNoteEntity(
            id = "rpsc_ci_4",
            stateName = "Rajasthan",
            examBody = "RPSC Basic Computer Instructor",
            title = "4. Computer Networks, OSI Model & Protocols",
            quickFacts = "Paper-II Core · 7 OSI Layers · IPv4/Subnetting · TCP vs UDP · Ports",
            keyPoints = "7 OSI Layers (Bottom → Top): Physical (Bits), Data Link (Frames), Network (Packets), Transport (Segments), Session, Presentation, Application\n" +
                "Devices: Hub/Repeater (L1), Switch/Bridge (L2 MAC), Router (L3 IP), Gateway (L7 protocol conversion)\n" +
                "Common Ports: FTP 20/21 · SSH 22 · Telnet 23 · SMTP 25 · DNS 53 · HTTP 80 · POP3 110 · HTTPS 443 · MySQL 3306\n" +
                "IPv4 Classes: A (1–126, /8), B (128–191, /16), C (192–223, /24), D (224–239 Multicast), Loopback 127.0.0.1; IPv6 = 128-bit hex\n" +
                "TCP: Connection-oriented, reliable, 3-way handshake (SYN, SYN-ACK, ACK) | UDP: Connectionless, faster (DNS, streaming)",
            schemesAndRivers = "Remember OSI order: 'Please Do Not Throw Sausage Pizza Away' (Physical → Application)."
        ),
        StateExamNoteEntity(
            id = "rpsc_ci_5",
            stateName = "Rajasthan",
            examBody = "RPSC Basic Computer Instructor",
            title = "5. Programming (C / C++ / Java / Python) & OOPs",
            quickFacts = "Paper-II Core · Pointers · Structures vs Unions · 4 OOP Pillars",
            keyPoints = "4 OOP Pillars: Encapsulation (data hiding), Abstraction (hiding complexity), Inheritance (code reuse), Polymorphism (overloading/overriding)\n" +
                "C Struct vs Union: Struct allocates sum of all member sizes; Union shares memory equal to its largest member\n" +
                "Compile-time Polymorphism: Function/Operator Overloading | Runtime Polymorphism: Virtual Functions / Method Overriding (vtable)\n" +
                "Java: Platform-independent via Bytecode + JVM; no multiple class inheritance (uses Interfaces); Python: dynamically typed, interpreted\n" +
                "Storage Classes in C: auto (stack), register (CPU), static (retains value, data segment), extern (global linkage)",
            schemesAndRivers = "Shortcut: Static variables & global uninitialized variables default to 0; local auto variables hold garbage."
        ),
        StateExamNoteEntity(
            id = "rpsc_ci_6",
            stateName = "Rajasthan",
            examBody = "RPSC Basic Computer Instructor",
            title = "6. Data Structures & Algorithms (DSA)",
            quickFacts = "Paper-II Core · Stack/Queue · Trees/Graphs · Time Complexities",
            keyPoints = "Stack = LIFO (recursion, undo, infix→postfix); Queue = FIFO (BFS, CPU ready queue, circular buffer)\n" +
                "Binary Tree Traversals: Inorder (L-Root-R → sorted in BST), Preorder (Root-L-R), Postorder (L-R-Root)\n" +
                "Sorting Best/Worst: Merge Sort O(n log n) always (stable), Quick Sort avg O(n log n) / worst O(n²), Heap Sort O(n log n) in-place\n" +
                "Searching: Linear O(n), Binary Search O(log n) on sorted arrays | Graph: BFS (Queue, shortest unweighted path), DFS (Stack)\n" +
                "Minimum Spanning Tree: Kruskal's (Union-Find, greedy edges) & Prim's | Dijkstra's shortest path (non-negative weights)",
            schemesAndRivers = "Height of a balanced BST (AVL tree) with n nodes is O(log n), with balance factor in {−1, 0, +1}."
        ),
        StateExamNoteEntity(
            id = "rpsc_ci_7",
            stateName = "Rajasthan",
            examBody = "RPSC Basic Computer Instructor",
            title = "7. Software Engineering, SDLC & Testing",
            quickFacts = "Paper-II Core · Waterfall / Agile / Spiral · Cohesion · Testing Types",
            keyPoints = "SDLC Models: Waterfall (linear, clear reqs), Spiral (risk-driven, Boehm), Prototype (unclear UI), Agile/Scrum (iterative sprints)\n" +
                "Good Design Rule: HIGH Cohesion (single focused responsibility inside a module) & LOW Coupling (minimal dependency between modules)\n" +
                "Black-Box Testing: Functional, ignores internal code (Boundary Value Analysis, Equivalence Partitioning)\n" +
                "White-Box Testing: Structural, tests paths/branches (Cyclomatic Complexity V(G) = E − N + 2P)\n" +
                "Verification ('Are we building the product right?') vs Validation ('Are we building the right product?')",
            schemesAndRivers = "Remember: Functional cohesion is the BEST cohesion; Content coupling is the WORST coupling."
        ),
        StateExamNoteEntity(
            id = "rpsc_ci_8",
            stateName = "Rajasthan",
            examBody = "RPSC Basic Computer Instructor",
            title = "8. Web Tech, Cyber Security & Pedagogy",
            quickFacts = "Paper-II Core · HTML/JS/XML · Cryptography · IT Pedagogy",
            keyPoints = "HTML5 semantic tags (<header>, <nav>, <article>, <canvas>); CSS box model (Content → Padding → Border → Margin)\n" +
                "Symmetric Encryption: Single shared key (AES, DES) — fast | Asymmetric: Public + Private key pair (RSA, ECC) — key exchange & signatures\n" +
                "Hashing: One-way fixed digest (SHA-256) | Attacks: SQL Injection (parameterized queries prevent), XSS (sanitize output), DDoS, Phishing\n" +
                "IT Pedagogy: Bloom's Taxonomy (Remember → Understand → Apply → Analyze → Evaluate → Create); Formative vs Summative assessment\n" +
                "E-learning Models: Synchronous (live class) vs Asynchronous (recorded/LMS), Blended & Flipped Classroom approaches",
            schemesAndRivers = "SSL/TLS uses Asymmetric crypto (RSA/ECDH) for handshake, then switches to Symmetric crypto (AES) for fast data transfer."
        )
    )

    fun mockPaper(): QuestionPaperEntity = QuestionPaperEntity(
        id = "mock_rpsc_ci_1",
        exam = "State PSC",
        title = "RPSC Basic Computer Instructor (Paper-II) Mock",
        year = 2026,
        durationMinutes = 12,
        totalMarks = 10,
        questionCount = 10,
        isDownloaded = true,
        isMockTest = true,
        marksPerCorrect = 1.0,
        negativeMark = 0.33,
        patternSummary = "+1.0 / −0.33 · RPSC 1/3 Negative Marking",
        sectionsSummary = "OS · DBMS · Networks · DSA · OOPs · Logic · SE · Security · Pedagogy",
        stateName = "Rajasthan"
    )

    fun mockQuestions(): List<PaperQuestionEntity> = listOf(
        PaperQuestionEntity("mq_rci_1", "mock_rpsc_ci_1", 1, "Logic & Architecture",
            "Which two logic gates are known as 'universal gates' because they can implement any Boolean function?",
            "AND and OR", "NAND and NOR", "XOR and XNOR", "NOT and AND", 1,
            "NAND and NOR gates are functionally complete; any logic circuit can be constructed using only NANDs or only NORs."),
        PaperQuestionEntity("mq_rci_2", "mock_rpsc_ci_1", 2, "Operating Systems",
            "Which page replacement algorithm can exhibit Belady's Anomaly (more frames leading to more page faults)?",
            "LRU", "Optimal", "FIFO", "LFU", 2,
            "FIFO is not a stack algorithm and suffers from Belady's Anomaly; LRU and Optimal are immune to it."),
        PaperQuestionEntity("mq_rci_3", "mock_rpsc_ci_1", 3, "DBMS",
            "In which normal form is a table free from transitive dependencies on the primary key (assuming 2NF)?",
            "1NF", "2NF", "3NF", "BCNF", 2,
            "3NF removes transitive dependencies where a non-prime attribute depends on another non-prime attribute."),
        PaperQuestionEntity("mq_rci_4", "mock_rpsc_ci_1", 4, "Networks",
            "Which TCP port number is reserved by default for HTTPS (HTTP over TLS/SSL)?",
            "80", "21", "443", "53", 2,
            "HTTP uses port 80, FTP uses 20/21, DNS uses 53, and HTTPS uses port 443."),
        PaperQuestionEntity("mq_rci_5", "mock_rpsc_ci_1", 5, "DSA",
            "Which binary tree traversal visits nodes in strictly sorted ascending order for a Binary Search Tree (BST)?",
            "Preorder", "Inorder", "Postorder", "Level-order", 1,
            "Inorder traversal (Left → Root → Right) yields keys of a BST in ascending sorted order."),
        PaperQuestionEntity("mq_rci_6", "mock_rpsc_ci_1", 6, "DSA",
            "What is the worst-case time complexity of Merge Sort on an array of n elements?",
            "O(n)", "O(n log n)", "O(n²)", "O(log n)", 1,
            "Merge Sort divides the array evenly every step and merges in linear time, guaranteeing O(n log n) in best, average, and worst cases."),
        PaperQuestionEntity("mq_rci_7", "mock_rpsc_ci_1", 7, "OOPs",
            "In C++, a 'struct' differs from a 'union' primarily because:",
            "Union cannot hold integers", "Union members share the same memory location",
            "Struct cannot be passed to functions", "Union supports inheritance only", 1,
            "A struct allocates separate memory for every member; a union overlaps all members in memory sized to its largest field."),
        PaperQuestionEntity("mq_rci_8", "mock_rpsc_ci_1", 8, "Software Engg.",
            "Desirable modular software design aims for:",
            "Low cohesion and high coupling", "High cohesion and low coupling",
            "High cohesion and high coupling", "Low cohesion and low coupling", 1,
            "High cohesion keeps a module focused on one task; low coupling minimizes inter-module ripple effects."),
        PaperQuestionEntity("mq_rci_9", "mock_rpsc_ci_1", 9, "Cyber Security",
            "Which defense is the primary best practice to prevent SQL Injection attacks?",
            "Parameterized queries (Prepared Statements)", "Using HTTP instead of HTTPS",
            "Storing passwords in plaintext", "Disabling browser cookies", 0,
            "Prepared statements separate SQL structure from user input so injected text is never executed as SQL commands."),
        PaperQuestionEntity("mq_rci_10", "mock_rpsc_ci_1", 10, "Pedagogy",
            "In Bloom's Revised Taxonomy, which cognitive level sits at the highest tier?",
            "Understand", "Apply", "Analyze", "Create", 3,
            "Bloom's Revised Taxonomy progresses: Remember → Understand → Apply → Analyze → Evaluate → Create.")
    )
}
