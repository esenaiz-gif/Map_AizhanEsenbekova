# Java HashMap Practice Tasks

## Project Overview

This repository contains a collection of **Java practice exercises focused on `HashMap`** and related collection operations.

The goal of these tasks is to practice:

* Creating and manipulating `HashMap`
* Understanding common map methods
* Iterating through keys, values, and entries
* Solving algorithmic problems using maps
* Working with frequency counters and grouping

These exercises are designed for students learning **Java Collections Framework** and improving problem-solving skills.

---

# Topics Covered

The exercises explore many important `HashMap` operations, including:

* `put()`
* `get()`
* `containsKey()`
* `remove()`
* `isEmpty()`
* `clear()`
* `getOrDefault()`
* `putIfAbsent()`
* `replace()`
* `keySet()`
* `values()`
* `entrySet()`
* `computeIfAbsent()`
* `merge()`
* Iterators and safe removal

---

# Exercises Included

## Basic HashMap Operations

### 1. Create & Put

Create a `HashMap<String, Integer>` storing **student → score** and insert several entries.

### 2. Get & containsKey

Retrieve values using `get()` and check existence with `containsKey()`.

### 3. Update Existing Value

Update a student's score and print the previous value.

### 4. Remove by Key

Remove entries using `remove()` and check if removal was successful.

### 5. isEmpty & clear

Check if a map is empty before and after using `clear()`.

### 6. getOrDefault

Safely retrieve values with a default fallback.

### 7. putIfAbsent

Insert values only if a key does not already exist.

### 8. replace

Update values conditionally or unconditionally using `replace()`.

---

## Iteration and Analysis

### 9. Iterate Over Keys, Values, and Entries

Print:

* All keys using `keySet()`
* All values using `values()`
* Key-value pairs using `entrySet()`

### 10. Count Scores ≥ 80

Count how many students have scores greater than or equal to 80.

### 11. Find Maximum Score

Identify the highest score and the student(s) who achieved it.

---

# Algorithmic Map Problems

### 12. Word Frequency Counter

Count how many times each word appears in a sentence.

### 13. Character Frequency

Count occurrences of characters in a string.

### 14. Group Words by Length

Group words into a map based on their length.

Example:

```
3 → ["sun", "map"]
4 → ["java", "loop"]
```

### 15. First Non-Repeating Character

Find the first character in a string that appears only once.

### 16. Two-Sum Problem

Find two numbers in an array that sum to a target value using a map.

### 17. Detect Duplicates

Count repeated items in a list.

---

# Advanced HashMap Exercises

### 18. Equals & Order-Insensitivity

Demonstrate that two maps with the same entries are equal even if inserted in different orders.

### 19. Conditional Removal

Remove entries based on conditions while safely iterating.

### 20. Merge Scores

Combine scores from multiple maps using the `merge()` method.

### 21. Invert a Map

Transform a structure from:

```
student → score
```

to

```
score → List<student>
```

### 22. Top-K Frequent Words

Find the most frequently occurring words in a dataset.

---

# Project Structure

```
HashMapPractice
│
├── Main.java
└── README.md
```

The `Main.java` file contains implementations of all exercises.

---

# Requirements

* Java 8 or higher
* Any Java IDE (IntelliJ IDEA, Eclipse, VS Code)

---

# How to Run

1. Clone the repository

```bash
git clone https://github.com/your-username/hashmap-practice.git
```

2. Open the project in your IDE.

3. Run:

```
Main.java
```

---

# Learning Objectives

By completing these exercises, you will learn:

* Efficient use of `HashMap`
* Map iteration techniques
* Frequency counting patterns
* Solving algorithmic problems with maps
* Safe modification during iteration

---

⭐ This repository is intended as **practice material for mastering Java HashMaps and collection-based problem solving.**
