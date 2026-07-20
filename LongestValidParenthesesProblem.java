import java.util.Stack;

public class LongestValidParenthesesProblem {

    public static int longestValidParentheses(String s) {
        Stack<Integer> stack = new Stack<>();
        stack.push(-1); // Base index for valid substring

        int maxLength = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                stack.push(i);
            } else {
                if (!stack.isEmpty()) {
                    stack.pop();
                }

                if (stack.isEmpty()) {
                    stack.push(i);
                } else {
                    maxLength = Math.max(maxLength, i - stack.peek());
                }
            }
        }

        return maxLength;
    }

    public static void main(String[] args) {
        String[] tests = {"(()", ")()())", "", "()(()))))"};

        for (String s : tests) {
            System.out.println("Input: " + (s.isEmpty() ? "\"\"" : s));
            System.out.println("Output: " + longestValidParentheses(s));
            System.out.println();
        }
    }
}