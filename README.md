# Java DSA & Advanced Java Playground

A comprehensive Java workspace covering **Data Structures & Algorithms**, **Object-Oriented Programming**, and **Advanced Java** concepts — from basics to advanced topics like Graphs, Tries, Backtracking, Multithreading, Lambda, and GUI programming.

## Topics Covered

### `src/` — Core Java, DSA & OOPs

| Category | Files |
|---|---|
| **Star Patterns** | `Star1` – `Star16`, `Specialstar`, `Triangle` |
| **Recursion** | `Recursion1` – `Recursion22`, `Recusrion1` |
| **Arrays** | `Array1`, `Array2`, `Araay2d`, `Araay2dd`, `Darray`, `AraayList1` |
| **Searching** | `Linearsearch`, `Binaryseacrh` |
| **Sorting** | `Bubble`, `Selection`, `Insertsrt`, `Mergesort`, `Quicksort`, `Quicksort2` |
| **Linked Lists** | `Linkedlist1`, `LinkedList2`, `LinkedList3`, `LLcopy`, `LLloop`, `Removecyclell`, `CollectionsLL` |
| **Stacks** | `Stack11`, `Stack12`, `StackbyCollections`, `ReverseStack`, `Insertbottom` |
| **Queues** | `Basicqueue`, `Queue2`, `Queue3`, `LLQueue`, `LLqeueu`, `Collectionsqueue`, `Collectionsqueue2`, `Collectionsqueue4`, `CollectionsQueue5` |
| **Binary Trees** | `Binarytree1`, `Binarytree2`, `Binarytree3` |
| **BST** | `BSt1`, `Bst3` |
| **Graphs** | `Graph1` – `Graph13`, `GraphDijkstra` |
| **Tries** | `Trie1` – `Trie5` |
| **Hashmaps** | `Hasmap1`, `Hashmap2` – `Hashmap7`, `HashMap5` |
| **HashSet** | `Hashset111` |
| **Backtracking** | `Bactracking1`, `Backtracking2sudoku`, `Backtracking3Queen` |
| **OOPs Concepts** | `Oops1` – `Oops12`, `Oops15` |
| **Strings** | `Str1` – `Str5`, `StrR`, `Strrev1`, `Strrev2` |
| **Multi-threading** | `Multthread`, `Mythread1`, `Thread4`, `Threadpr1`, `Synchrozied1`, `YYield` |
| **Math & Numbers** | `Factorial`, `Fiboo`, `Gcd`, `Prime`, `Primefact`, `Avg`, `Great`, `Sum2`, `Sumodd`, `Poow`, `Pow`, `Infi`, `infini2`, `circlefunc`, `Table` |
| **GUI (Swing/AWT)** | `PigGui`, `RealTimeClockGui` |
| **Lambdas & FI** | `LambdaEve` |
| **Collections Framework** | `Foreach`, `ITERATOR2`, `Sortarray` |
| **Date & Time** | `Date2`, `Calenderc` |
| **I/O & Encoding** | `Base65` |
| **Inheritance / Diamond** | `Diamondop` |
| **Generics / References** | `Rference1` |
| **Command Line** | `CommandLineArguments`, `Switch1` |
| **Quiz Project** | `Quiz-project1/` => `Main`, `Question`, `QuestionService` |
| **Java Basics** | `HELLO`, `App`, `App2`, `Conditions`, `OPerator`, `Loop` – `Loop4`, `Calculator`, `Aeves`, `AVI`, `AVII`, `B21`, `Fun`, `Get`, `NUmber`, `VARA`, `Votefunc`, `ABCD`, `Build`, `Clsbt`, `Demo`, `Intern2`, `Intre`, `MYJAVA`, `Practice`, `STUDENT`, `Testabs`, `Untitiled`, `Untitled2`, `Updatebt`, `Setbt`, `Mult`, `Main`, `Main2`, `Test`, `Exercise1` – `Exercise3` |

## Project Structure

```
myjavacodes/
├── src/                          # All Java source files
│   ├── Star*.java               # Star/number pattern programs
│   ├── Recursion*.java          # Recursion problems (1-22)
│   ├── Graph*.java              # Graph algorithms (1-13 + Dijkstra)
│   ├── Binarytree*.java / BSt*  # Binary tree & BST
│   ├── Trie*.java               # Trie data structure
│   ├── Hashmap*.java / Hasmap*  # HashMap implementations
│   ├── Linkedlist*.java / LL*   # Linked List implementations
│   ├── Stack*.java              # Stack implementations
│   ├── Queue*.java              # Queue implementations
│   ├── Oops*.java               # OOP concepts (1-15)
│   ├── Str*.java                # String programs
│   ├── Backtracking*.java       # Backtracking (N-Queens, Sudoku)
│   ├── Sort*.java               # Sorting algorithms
│   ├── PigGui.java              # Pig GUI game (Swing)
│   ├── RealTimeClockGui.java    # Real-time clock GUI
│   ├── LambdaEve.java           # Lambda expressions
│   ├── Thread*.java / Synch*    # Multithreading
│   ├── Diamondop.java           # Diamond problem
│   ├── Quiz-project1/           # Quiz application project
│   └── ... (210+ .java files)
│
├── bin/                         # Compiled .class files (gitignored)
├── lib/                         # External dependencies (empty)
├── .gitignore
└── README.md
```

## How to Run

### Prerequisites
- Java JDK 8+
- VS Code (recommended) or any Java IDE

### Compile & Run (via terminal)
```bash
# Navigate to project root
cd myjavacodes

# Compile a specific file
javac -d bin src/Star1.java

# Run the compiled class
java -cp bin Star1
```

### Using VS Code
1. Open the `myjavacodes` folder in VS Code
2. Install the **Extension Pack for Java** (vscjava.vscode-java-pack)
3. Open any `.java` file and press `F5` to run

## What's Included (by topic)

### Data Structures
- Arrays, 2D Arrays, ArrayList
- Linked Lists (Singly, Collections)
- Stacks (Array, LinkedList, Collections)
- Queues (Array, Circular, LinkedList, Collections)
- Binary Trees, BST
- Graphs (Adjacency List, DFS, BFS, Dijkstra)
- Tries
- HashMaps & HashSet

### Algorithms
- Sorting: Bubble, Selection, Insertion, Merge, Quick
- Searching: Linear, Binary
- Recursion (22 problems)
- Backtracking: N-Queens, Sudoku, Maze
- Graph Algorithms: BFS, DFS, Dijkstra's Shortest Path

### OOP Concepts
- Classes & Objects, Constructors
- Inheritance, Polymorphism
- Abstraction, Interfaces
- Method Overloading & Overriding
- Packages

### Advanced Java
- Swing GUI — Pig Game (`PigGui.java`), Real-Time Clock (`RealTimeClockGui.java`)
- Multithreading — Thread creation, synchronization (`Synchrozied1`, `Thread4`, `Threadpr1`, `YYield`)
- Lambda Expressions & Functional Interfaces (`LambdaEve`)
- Collections Framework — Iterator, ForEach, sorting (`ITERATOR2`, `Foreach`, `Sortarray`)
- Custom Exceptions (`Exercise1`–`Exercise3`)
- Date/Calendar API (`Date2`, `Calenderc`)
- Command-Line Arguments (`CommandLineArguments`)
- Type References & Generics (`Rference1`)
- Diamond Problem & Multiple Inheritance (`Diamondop`)
- Base64 Encoding (`Base65`)

## License

This project is for educational purposes. Free to use and modify.
