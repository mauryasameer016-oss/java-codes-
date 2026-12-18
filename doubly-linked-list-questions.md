# Doubly Linked List Practice Questions

A **doubly linked list** is a list of nodes where each node stores:
- `data`: the value in the node
- `prev`: a link to the previous node
- `next`: a link to the next node

The list usually keeps two references:
- `head`: the first node
- `tail`: the last node

For these problems, use Java and create a `Node` class with `data`, `prev`, and `next`.

---

## Question 1: Create and Print a Doubly Linked List

Write a Java program that creates a doubly linked list and prints its elements in both directions.

### What to do
1. Read the number of nodes, `n`.
2. Read `n` integer values.
3. Create one node for each value and connect the nodes.
4. Print the list from `head` to `tail`.
5. Print the list from `tail` to `head`.

### Input format
- First line: an integer `n`, the number of nodes.
- Second line: `n` space-separated integers.

### Output format
- First line: list from left to right.
- Second line: list from right to left.

### Example
**Input**
```
5
10 20 30 40 50
```

**Output**
```
Forward: 10 20 30 40 50
Backward: 50 40 30 20 10
```

---

## Question 2: Insert a Node at the Beginning and at the End

Write a Java program that inserts a new node at the beginning of a doubly linked list and then inserts another node at the end.

### What to do
1. Read the number of existing nodes, `n`, and their values.
2. Build the doubly linked list.
3. Read a value and insert it at the beginning.
4. Read another value and insert it at the end.
5. Print the final list from beginning to end.

### Input format
- First line: an integer `n`.
- Second line: `n` space-separated integers.
- Third line: the value to insert at the beginning.
- Fourth line: the value to insert at the end.

### Output format
Print the final list from `head` to `tail`.

### Example
**Input**
```
3
10 20 30
5
40
```

**Output**
```
5 10 20 30 40
```

---

## Question 3: Insert a Node After a Given Index

Write a Java program that inserts a new node after a given index in a doubly linked list.

For this question, use **zero-based indexing**: the first node is at index `0`, the second is at index `1`, and so on.

### What to do
1. Read the number of nodes, `n`, and their values.
2. Build the doubly linked list.
3. Read an index and a new value.
4. Insert the new node immediately after the node at that index.
5. Print the updated list from beginning to end.

### Input format
- First line: an integer `n`.
- Second line: `n` space-separated integers.
- Third line: the index after which to insert.
- Fourth line: the new value.

### Output format
Print the updated list from `head` to `tail`.

### Example
**Input**
```
4
10 20 30 40
1
25
```

**Output**
```
10 20 25 30 40
```

If the index is invalid, print `Invalid index` and leave the list unchanged.

---

## Beginner tips
- When inserting at the beginning, update the old head's `prev` reference.
- When inserting at the end, update the old tail's `next` reference.
- When inserting in the middle, update both `prev` and `next` links of the surrounding nodes.
- Remember to update `head` or `tail` when the list was empty or an insertion changes an endpoint.
- Test your code with a list containing one node and with an empty list where appropriate.
