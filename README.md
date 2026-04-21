# Binary Search Tree (BST) Implementation in Java

A hierarchical data structure implementation that maintains data in a sorted manner, allowing for efficient search, insertion, and deletion operations. This project showcases advanced **Recursive Algorithms** and tree analysis techniques.

---

## 🚀 Standardized Features

Following our series' **Standardized Terminology**, this implementation includes:

* **`isEmpty()`**: Checks if the tree has a root node (Standardized from `empty`).
* **`size()`**: Tracks the total number of nodes in the tree.
* **`display()`**: Integrated within various traversal methods to visualize the tree structure.
* **Core Logic**:
    * `insert(E data)`: Recursive insertion maintaining BST properties.
    * `delete(E data)`: Handles deletion for nodes with 0, 1, or 2 children.
    * `search(E data)`: Efficiently locates values within the tree.

---

## 🧠 Advanced Tree Analysis

This implementation goes beyond basic operations to include structural analysis:
* **Balance Checks**: Methods like `isBalanced()` and `isPerfectTree()` to analyze tree height and density.
* **Traversals**: Full support for `Pre-Order`, `In-Order`, `Post-Order`, and **`Level-Order`** (BFS) traversals.
* **Property Insights**: Find the `min`, `max`, number of leaves, and the degree of any specific node.
* **Mirroring**: A dedicated `mirror()` function to flip the entire tree structure.

---

## 📊 Complexity Analysis

| Operation | Average Time | Worst Case (Skewed) |
| :--- | :--- | :--- |
| **Search** | $O(\log n)$ | $O(n)$ |
| **Insertion** | $O(\log n)$ | $O(n)$ |
| **Deletion** | $O(\log n)$ | $O(n)$ |

---

## 📂 File Structure

To ensure the tree functions correctly, especially for **Level-Order** traversal, include:
* **`BST.java`**: The primary logic and recursive methods.
* **`TreeNode.java`**: The node structure containing data, Left, and Right references.
* **`Queue.java`**: Required for `levelOrder` traversals (uses the FIFO principle).

---

## 📄 License
This project is open-source and available under the [MIT License](LICENSE).
