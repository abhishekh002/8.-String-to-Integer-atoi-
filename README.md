# LeetCode #8 — String to Integer (atoi)

## Problem
Implement `myAtoi(string s)` which converts a string to a 32-bit signed integer.

**Rules:**
1. Skip leading whitespace
2. Parse optional `+` or `-` sign
3. Read digits until a non-digit or end of string
4. Clamp to `[Integer.MIN_VALUE, Integer.MAX_VALUE]` on overflow

## Solution
- Time Complexity: O(n)
- Space Complexity: O(1)

## Run Tests
```bash
javac Solution.java SolutionTest.java
java SolutionTest
```

## Test Cases Covered
| Input | Expected |
|-------|----------|
| `"42"` | `42` |
| `"   -42"` | `-42` |
| `"4193 with words"` | `4193` |
| `"words and 987"` | `0` |
| `"2147483648"` | `2147483647` (overflow) |
| `"-2147483649"` | `-2147483648` (overflow) |
| `"+-12"` | `0` |
| `"0032"` | `32` |
