Day 36 – Dynamic Programming Advanced
This folder contains 12 Java solutions covering advanced Dynamic Programming patterns, including subset-sum DP, partition DP, knapsack, coin change, and string DP.
Problems Completed
No.	Problem	Java File	Main Concept
1	Subset Sum Equals Target	SubsetSumEqualsTarget.java	0/1 Subset Sum
2	Partition Equal Subset Sum	PartitionEqualSubsetSum.java	Subset Sum Transformation
3	Minimum Subset Sum Difference	MinimumSubsetSumDifference.java	Reachable Subset Sums
4	Count Subsets With Sum K	CountSubsetsWithSumK.java	Counting Subsets
5	Count Partitions With Given Difference	CountPartitionsWithGivenDifference.java	Partition Transformation
6	0/1 Knapsack	Knapsack01.java	0/1 Knapsack DP
7	Target Sum	TargetSum.java	Sign Assignment to Subset Sum
8	Coin Change	CoinChange.java	Unbounded Knapsack – Minimum Coins
9	Coin Change II	CoinChangeII.java	Unbounded Knapsack – Count Combinations
10	Longest Common Subsequence	LongestCommonSubsequence.java	2D String DP
11	Longest Palindromic Subsequence	LongestPalindromicSubsequence.java	LCS on Reversed String
12	Edit Distance	EditDistance.java	Insert, Delete and Replace DP
Concepts Practiced
- Subset Sum and partition-based DP
- 1D space-optimized DP
- Counting subsets and partitions
- 0/1 Knapsack
- Unbounded Knapsack
- Coin Change variations
- Target Sum transformation
- Longest Common Subsequence (LCS)
- Longest Palindromic Subsequence (LPS)
- Edit Distance
- Time and space complexity analysis
Complexity Summary
Problem	Time Complexity	Space Complexity
Subset Sum Equals Target	O(n × target)	O(target)
Partition Equal Subset Sum	O(n × target)	O(target)
Minimum Subset Sum Difference	O(n × totalSum)	O(totalSum)
Count Subsets With Sum K	O(n × target)	O(target)
Count Partitions With Given Difference	O(n × target)	O(target)
0/1 Knapsack	O(n × capacity)	O(capacity)
Target Sum	O(n × requiredSum)	O(requiredSum)
Coin Change	O(n × amount)	O(amount)
Coin Change II	O(n × amount)	O(amount)
Longest Common Subsequence	O(m × n)	O(m × n)
Longest Palindromic Subsequence	O(n²)	O(n²)
Edit Distance	O(m × n)	O(m × n)
Here, n is the number of array elements or coins, m and n are the two string lengths where applicable, and target, totalSum, capacity, and amount represent the relevant DP limits.
How to Compile and Run
Open PowerShell in this folder and compile/run any problem. For example:
javac SubsetSumEqualsTarget.java
java SubsetSumEqualsTarget
For another problem, replace the filename and class name with the matching Java file/class name.
Day 36 Status
- [x] Folder structure created
- [x] 12 Java problem files completed
- [x] Solutions compiled and tested
- [x] Individual solution commits pushed to GitHub
- [x] Day 36 documentation prepared
Day 36 – Dynamic Programming Advanced: Completed! 🎯