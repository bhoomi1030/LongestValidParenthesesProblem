# Longest Valid Parentheses

## Problem Statement
Given a string containing only '(' and ')', return the length of the longest valid (well-formed) parentheses substring.

## Solution
This solution uses a stack to keep track of indices of parentheses.

Algorithm:
1. Initialize the stack with -1.
2. Traverse the string.
3. Push the index of every '('.
4. For every ')', pop the stack.
5. If the stack becomes empty, push the current index.
6. Otherwise, calculate the length of the current valid substring and update the maximum length.

File: [LongestValidParenthesesProblem.java](LongestValidParenthesesProblem.java#L1-L200)

## Time Complexity
O(n)

## Space Complexity
O(n)

## Language
Java
