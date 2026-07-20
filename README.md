# Longest Valid Parentheses — Java Solution

Problem: Given a string containing only the characters `(` and `)`, return the length of the longest valid (well-formed) parentheses substring.

Examples:
- Input: `"(()"` → Output: `2`
- Input: `")()())"` → Output: `4`
- Input: `""` → Output: `0`

Solution
- File: [LongestValidParenthesesProblem.java](LongestValidParenthesesProblem.java#L1-L200)
- Approach: use a stack of indices to track the last unmatched position and compute lengths in a single pass.
- Complexity: O(n) time, O(n) extra space.

How to run
1. Open a terminal in the project directory (note: the directory name on this system ends with a trailing space):
```bash
cd "/Users/bhoomi/Desktop/Longest_valid_parar "
```
2. Compile and run:
```bash
javac LongestValidParenthesesProblem.java
java -cp . LongestValidParenthesesProblem
```

One-liner (compile then run):
```bash
javac LongestValidParenthesesProblem.java && java -cp . LongestValidParenthesesProblem
```

Create a public GitHub repository (manual or via GitHub CLI):

Using GitHub CLI (`gh`) to create and push:
```bash
cd "/Users/bhoomi/Desktop/Longest_valid_parar "
git init
git add .
git commit -m "Add solution and README"
gh repo create <your-username>/LongestValidParenthesesProblem --public --source=. --remote=origin --push
```

Or create a repo on github.com and then push:
```bash
git remote add origin https://github.com/<your-username>/LongestValidParenthesesProblem.git
git branch -M main
git push -u origin main
```

If you'd like, I can try to create the remote repo for you using `gh` (requires you to be logged in).

License / Notes
- This is a small assignment solution — include it in a public repo only if you are comfortable sharing.
