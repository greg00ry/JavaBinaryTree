# DrzewoBinarne

A Binary Search Tree (BST) implementation in Java that stores and manages `String` values ordered lexicographically.

## Project Structure

```
src/StringTree/
├── Main.java                       # Entry point – usage examples
├── Tree.java                       # BST implementation
├── Node.java                       # Tree node class
├── ValueExistsException.java       # Exception – duplicate value
├── ValueDoesntExistException.java  # Exception – value not found
└── TreeIsEmptyException.java       # Exception – empty tree
```

## Features

| Method | Description |
|---|---|
| `insert(String value)` | Inserts a value, prevents duplicates |
| `contains(String value)` | Searches for a node by value |
| `display()` | Preorder traversal: root → left → right |
| `displayAsc()` | Inorder traversal: left → root → right (ascending) |
| `displayDsc()` | Postorder traversal: right → root → left (descending) |
| `getMin()` | Returns the minimum value in the tree |
| `getMax()` | Returns the maximum value in the tree |
| `deleteNode(String value)` | Removes a node (handles all 3 deletion cases) |

## Exceptions

- `ValueExistsException` – thrown when inserting a duplicate value
- `ValueDoesntExistException` – thrown when deleting a non-existent value
- `TreeIsEmptyException` – thrown when performing an operation on an empty tree

## Build & Run

**Compile:**
```bash
javac -d out/production/DrzewoBinarne src/StringTree/*.java
```

**Run:**
```bash
java -cp out/production/DrzewoBinarne StringTree.Main
```

Or run directly from IntelliJ IDEA (JDK 19).

## Usage Example

```java
Tree tree = new Tree();
tree.insert("Tomasz");
tree.insert("Antek");
tree.insert("Paulina");

tree.displayAsc();   // prints values in alphabetical order
tree.getMin();       // returns "Antek"
tree.getMax();       // returns "Tomasz"
tree.deleteNode("Antek");
```

## Requirements

- Java 19+
