/*
 * Evaluate Postfix (Reverse Polish Notation) Expression Using Stack
 * Problem:
 * Given an array of tokens representing an arithmetic expression in Postfix
 * (Reverse Polish) notation with operators +, -, *, /, evaluate and return
 * the integer result.
 *
 * Approach:
 * 1. Create an empty integer stack.
 * 2. Scan each token from left to right:
 *    - If the token is an operator (+, -, *, /), pop the top two operands:
 *      right = stack.pop(), left = stack.pop().
 *      Apply (left op right) and push the result back onto the stack.
 *    - Otherwise, parse the token as an integer and push it onto the stack.
 * 3. The single remaining value in the stack is the final answer.
 *
 * Time Complexity: O(n), where n is the number of tokens
 * Space Complexity: O(n)
 *
 * Name: Utakarsh Jain
 * Date: 07/10/2026
 */

import java.util.ArrayDeque;
import java.util.Deque;

public class EvaluatePostfix {

    // Function to evaluate a postfix expression
    public static int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<>();

        for (String token : tokens) {
            switch (token) {
                case "+":
                    stack.push(stack.pop() + stack.pop());
                    break;
                case "-": {
                    int right = stack.pop();
                    int left = stack.pop();
                    stack.push(left - right); // preserve operand order
                    break;
                }
                case "*":
                    stack.push(stack.pop() * stack.pop());
                    break;
                case "/": {
                    int right = stack.pop();
                    int left = stack.pop();
                    stack.push(left / right); // integer division
                    break;
                }
                default:
                    stack.push(Integer.parseInt(token)); // push numeric operand
            }
        }

        return stack.pop();
    }

    public static void main(String[] args) {
        String[] expr = {"2", "1", "+", "3", "*"}; // (2 + 1) * 3 = 9
        System.out.println("Postfix Result: " + evalRPN(expr));
    }
}
