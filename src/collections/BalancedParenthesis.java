package collections;

import java.util.Stack;

public class BalancedParenthesis {
	
	static boolean isBalanced(String input) {
		Stack<Character> stack = new Stack<>();
		
		for (char c : input.toCharArray()) {
			if (c =='}') stack.push(c);
			else if (c == '{') {
				if (stack.isEmpty() || stack.pop() != '{') {
					return false; // Unmatched ccosing brace
				}
			} else if (c == ')') {
				if (stack.isEmpty() || stack.pop() != '(') {
					return false; // Unmatched closing parenthesis
				}
			} else if (c == '(') {
				stack.push(c);
			} else if (c == ']') {
				if (stack.isEmpty() || stack.pop() != '[') {
					return false; // Unmatched closing bracket
				}
			} else if (c == '[') {
				stack.push(c);
			}
		}
		return stack.isEmpty(); // If stack is empty, all parentheses are balanced
	}
	
	public static void main(String[] args) {
        System.out.println(isBalanced("(())")); // true
        System.out.println(isBalanced("(()"));  // false
    }
	

}
