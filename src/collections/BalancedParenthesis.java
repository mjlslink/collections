package collections;

import java.util.Stack;

public class BalancedParenthesis {
	
	static boolean isBalanced(String input) {
		Stack<Character> stack = new Stack<>();
		
		for (char c : input.toCharArray()) {
			if (c == '{' || c == '(' || c == '[') {
				stack.push(c);
			} else if (c == '}') {
				if (stack.isEmpty() || stack.pop() != '{') {
					return false;
				}
			} else if (c == ')') {
				if (stack.isEmpty() || stack.pop() != '(') {
					return false;
				}
			} else if (c == ']') {
				if (stack.isEmpty() || stack.pop() != '[') {
					return false;
				}
			}
		}
		return stack.isEmpty();   // If stack is empty, all parentheses are balanced
	}
	
	public static void main(String[] args) {
        System.out.println(isBalanced("(())")); // true
        System.out.println(isBalanced("(()"));  // false
    }
	

}
