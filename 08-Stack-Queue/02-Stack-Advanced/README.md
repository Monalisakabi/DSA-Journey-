# Day 22 – Stack Advanced Problems

## Overview
Day 22 focuses on advanced Stack concepts and problem-solving techniques using Monotonic Stack, Next Greater/Smaller Elements, and Stack-based algorithms.

## Problems Solved

| No. | Problem | Approach | Time Complexity | Space Complexity |
|---|---|---|---|---|
| 1 | Next Greater Element | Monotonic Decreasing Stack | O(n) | O(n) |
| 2 | Next Smaller Element | Monotonic Increasing Stack | O(n) | O(n) |
| 3 | Previous Greater Element | Monotonic Decreasing Stack | O(n) | O(n) |
| 4 | Previous Smaller Element | Monotonic Increasing Stack | O(n) | O(n) |
| 5 | Stock Span Problem | Monotonic Stack | O(n) | O(n) |
| 6 | Daily Temperatures | Monotonic Stack | O(n) | O(n) |
| 7 | Largest Rectangle in Histogram | Monotonic Stack | O(n) | O(n) |
| 8 | Maximal Rectangle | Histogram + Monotonic Stack | O(rows × cols) | O(cols) |
| 9 | Trapping Rain Water | Stack-based Approach | O(n) | O(n) |
| 10 | Asteroid Collision | Stack Simulation | O(n) | O(n) |
| 11 | Sum of Subarray Minimums | Previous/Next Smaller Elements | O(n) | O(n) |
| 12 | Online Stock Span | Monotonic Stack | O(n) amortized total | O(n) |

## Folder Structure

```text
02-Stack-Advanced/
│
├── NextGreaterElement.java
├── NextSmallerElement.java
├── PreviousGreaterElement.java
├── PreviousSmallerElement.java
├── StockSpanProblem.java
├── DailyTemperatures.java
├── LargestRectangleInHistogram.java
├── MaximalRectangle.java
├── TrappingRainWater.java
├── AsteroidCollision.java
├── SumOfSubarrayMinimums.java
├── OnlineStockSpan.java
│
└── README.md
```

## Important Concepts Learned

### 1. Monotonic Stack
- Monotonic Increasing Stack
- Monotonic Decreasing Stack
- Maintaining elements in sorted order
- Finding nearest greater and smaller elements

### 2. Stack Applications
- Stock Span Problem
- Daily Temperatures
- Asteroid Collision
- Online Stock Span

### 3. Advanced Stack Problems
- Largest Rectangle in Histogram
- Maximal Rectangle
- Trapping Rain Water
- Sum of Subarray Minimums

### 4. Problem-Solving Techniques
- Next Greater Element (NGE)
- Next Smaller Element (NSE)
- Previous Greater Element (PGE)
- Previous Smaller Element (PSE)
- Previous/Next Smaller Element contribution technique

## Key Takeaways

- A stack helps solve many array problems efficiently.
- Monotonic stacks reduce several O(n²) brute-force solutions to O(n).
- Each element is generally pushed and popped at most once.
- Stack-based algorithms are useful for nearest greater/smaller element problems.
- Understanding stack patterns makes advanced DSA problems easier.

## Day 22 Progress

- [x] Created Day 22 folder structure.
- [x] Solved 12 advanced Stack problems.
- [x] Practiced Monotonic Stack patterns.
- [x] Implemented solutions in Java.
- [x] Analyzed time and space complexity.
- [x] Created problem-wise Java files.
- [ ] Completed README documentation.
- [ ] Updated main repository README.

**Status: Day 22 – In Progress**