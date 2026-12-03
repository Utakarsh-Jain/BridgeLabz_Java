/*
 * Balanced Parentheses Checker Using Stack
 * Problem:
 * Given a string containing brackets '(', ')', '{', '}', '[', ']', determine
 * whether the brackets are properly balanced and nested in the correct order.
 *
 * Approach:
 * 1. Traverse each character in the input string.
 * 2. Push opening brackets ('(', '{', '[') onto a stack.
 * 3. When a closing bracket appears:
 *    - If the stack is empty, return false.
 *    - Pop the top bracket and verify it matches the current closing bracket.
 * 4. After scanning the entire string, return true iff the stack is empty.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 *
 * Name: Utakarsh Jain
 * Date: 07/10/2026
 */

import java.util.ArrayDeque;
import java.util.Deque;

public class BalancedParentheses {

    // Function to check if brackets in the expression are balanced
    public static boolean isBalanced(String expr) {
        if (expr == null) {
            return true;
        }

        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < expr.length(); i++) {
            char ch = expr.charAt(i);

            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch); // push opening bracket
            } else if (ch == ')' || ch == '}' || ch == ']') {
                if (stack.isEmpty()) {
                    return false; // closing bracket without matching opening
                }
                char top = stack.pop();
                if ((ch == ')' && top != '(') ||
                    (ch == '}' && top != '{') ||
                    (ch == ']' && top != '[')) {
                    return false; // mismatched bracket pair
                }
            }
        }

        return stack.isEmpty(); // balanced only if no unclosed brackets remain
    }

    public static void main(String[] args) {
        String s1 = "{[()]}";
        String s2 = "{[(])}";

        System.out.println(s1 + " is balanced? " + isBalanced(s1));
        System.out.println(s2 + " is balanced? " + isBalanced(s2));
    }
}
