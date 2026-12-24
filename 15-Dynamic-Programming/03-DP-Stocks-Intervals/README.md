# Day 37 – Dynamic Programming: Stocks and Intervals

## Problems completed

| # | Java file | Time | Extra space |
|---|---|---|---|
| 1 | `BestTimeToBuyAndSellStock.java` | O(n) | O(1) |
| 2 | `BestTimeToBuyAndSellStockII.java` | O(n) | O(1) |
| 3 | `BestTimeToBuyAndSellStockIII.java` | O(n) | O(1) |
| 4 | `BestTimeToBuyAndSellStockIV.java` | O(n × k) | O(k) |
| 5 | `BestTimeToBuyAndSellStockWithCooldown.java` | O(n) | O(1) |
| 6 | `BestTimeToBuyAndSellStockWithTransactionFee.java` | O(n) | O(1) |
| 7 | `MatrixChainMultiplication.java` | O(n³) | O(n²) |
| 8 | `MinimumCostToCutStick.java` | O(m³) | O(m²) |
| 9 | `BurstBalloons.java` | O(n³) | O(n²) |
| 10 | `BooleanParenthesization.java` | O(n³) | O(n²) |
| 11 | `PalindromePartitioningII.java` | O(n²) | O(n²) |
| 12 | `DistinctSubsequences.java` | O(n × m) | O(m) |

## Key concepts

- **Stock trading:** Track profit while holding or not holding a share, with transaction limits, cooldowns, or fees.
- **Interval DP:** Try each split or last action in an interval and combine the results of smaller intervals.
- **String DP:** Precompute palindromes or count target matches using a one-dimensional array.

## Run an example

From this folder, compile and run any class. For example:

```powershell
javac DistinctSubsequences.java
if ($LASTEXITCODE -eq 0) { java DistinctSubsequences }
```

Expected output: `Distinct Subsequences: 3`

## Completion

- [x] All 12 Java solutions
- [x] Day 37 documentation
