# 🚀 Sliding Window Pattern Cheat Sheet

## 1. Basic Template

```java
int left = 0;

for (int right = 0; right < n; right++) {

    // Add current element to window

    while (/* window condition is invalid */) {

        // Remove left element
        left++;
    }

    // Update answer
}
```

## 2. When to Use Sliding Window

- Contiguous subarrays.
- Substrings.
- Maximum or minimum window length.
- Problems involving consecutive elements.
- Problems that require expanding and shrinking a range.

## 3. Important Patterns

| Pattern | Example |
|---|---|
| Fixed-size window | Maximum sum of K elements |
| Variable-size window | Longest substring without repetition |
| Frequency window | Minimum Window Substring |
| Product window | Subarray Product Less Than K |

## 4. Interview Tips

1. Identify whether the problem involves a contiguous range.
2. Decide whether the window size is fixed or variable.
3. Select the appropriate data structure.
4. Expand the right pointer.
5. Shrink the left pointer when necessary.
6. Track the required answer.

## 5. Practice Problems

- Longest Substring Without Repeating Characters
- Maximum Points from Cards
- Longest Repeating Character Replacement
- Minimum Window Substring
- Subarray Product Less Than K

**Keep practicing and recognize the pattern!**