# LRU Cache System (Custom Implementation)

A high-performance **Least Recently Used (LRU) Cache** implementation in Java, engineered from the ground up to achieve **O(1)** time complexity for all core operations.

## 🚀 Why this project?
This project demonstrates a deep understanding of memory management and data structure optimization. Unlike standard implementations that rely on built-in Java collections, this system is built **from scratch** to showcase foundational engineering skills.

## 🛠️ Technical Specifications
- **Custom Hash Table:** Implemented with a manual hashing function and collision handling to ensure constant-time lookups.
- **Custom Doubly Linked List:** Manages element ordering, allowing O(1) removal and "move-to-front" logic.
- **Time Complexity:** - `get(key)`: **O(1)**
  - `put(key, value)`: **O(1)**
  - `remove(key)`: **O(1)**
  - `display()`:**O(N)**
- **Memory Efficiency:** Automatic eviction of the least recently used items when capacity is reached.

## 📂 Project Structure
- `LRUCache.java`: The core logic managing the interaction between the Hash Table and the List.
- `HashTable.java`: Custom mapping logic for key-to-node indexing.
- `DoublyLinkedList.java`: Pointer-based management for usage tracking.
- `Node.java`: The fundamental data unit storing pairs and pointers.

## 👨‍💻 Author
**Omar Sherif** *Cybersecurity Student | Competitive Programmer*
