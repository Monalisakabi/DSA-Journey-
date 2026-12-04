# 🚀 Day 17 – Two Pointers & Sliding Window

This folder contains five important DSA problems solved using Java, focusing on the Sliding Window and Two Pointers techniques.

## 🎯 Learning Objectives

- Understand the Sliding Window technique.
- Master variable-size and fixed-size windows.
- Practice two-pointer problem-solving.
- Use HashSet, HashMap, and frequency arrays.
- Optimize brute-force solutions.
- Analyze Time and Space Complexity.

## 📚 Problems Solved

| No. | Problem | Technique | Time Complexity |
|---|---|---|---|
| 1 | Longest Substring Without Repeating Characters | Sliding Window + HashSet | O(n) |
| 2 | Maximum Points You Can Obtain from Cards | Sliding Window | O(k) |
| 3 | Longest Repeating Character Replacement | Sliding Window + Frequency Array | O(n) |
| 4 | Minimum Window Substring | Sliding Window + HashMap | O(n + m) |
| 5 | Subarray Product Less Than K | Sliding Window + Two Pointers | O(n) |

## 📂 Folder Structure

```text
16-Two-Pointers-Sliding-Window/
│
├── LongestSubstringWithoutRepeatingCharacters.java
├── MaximumPointsFromCards.java
├── LongestRepeatingCharacterReplacement.java
├── MinimumWindowSubstring.java
├── SubarrayProductLessThanK.java
└── README.md
```

## 🧠 Concepts Practiced

### Sliding Window
- Fixed-size Sliding Window
- Variable-size Sliding Window
- Window Expansion and Shrinking
- Maximum and Minimum Window Problems

### Two Pointers
- Left and Right Pointers
- Dynamic Window Adjustment
- Efficient Subarray Processing

### Hashing
- HashSet
- HashMap
- Character Frequency Counting

## ⏱️ Complexity Analysis

- Most problems are solved in O(n) time.
- Minimum Window Substring takes O(n + m) time.
- Auxiliary space depends on the data structure used.
- Frequency arrays provide constant auxiliary space for a fixed character set.

## 🛠️ Language & Tools

- Java ☕
- Visual Studio Code
- Git
- GitHub

## 📈 Learning Progress

**Day 17 – 5 Problems Completed! 🎯**

Practiced advanced Sliding Window and Two Pointers techniques through five interview-oriented problems.

## 🚀 Key Takeaway

Learn to expand, shrink, and maintain a window efficiently to solve complex substring and subarray problems.

**Keep Learning. Keep Coding. Keep Growing!**

## 🔍 Detailed Problem Analysis

### 1. Longest Substring Without Repeating Characters
- Approach: Sliding Window + HashSet
- Time Complexity: O(n)
- Space Complexity: O(min(n, k))

### 2. Maximum Points You Can Obtain from Cards
- Approach: Sliding Window + Two Pointers
- Time Complexity: O(k)
- Space Complexity: O(1)

### 3. Longest Repeating Character Replacement
- Approach: Sliding Window + Frequency Array
- Time Complexity: O(n)
- Space Complexity: O(1)

### 4. Minimum Window Substring
- Approach: Sliding Window + HashMap
- Time Complexity: O(n + m)
- Space Complexity: O(k)

### 5. Subarray Product Less Than K
- Approach: Sliding Window + Two Pointers
- Time Complexity: O(n)
- Space Complexity: O(1)

---

## 💡 Key Learning

- Use HashSet to track unique characters.
- Use HashMap to track character frequencies.
- Use a frequency array for uppercase character problems.
- Expand and shrink windows to optimize substring problems.
- Use two pointers to avoid unnecessary nested loops.