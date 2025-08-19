package collections;

import java.util.Scanner;
import java.util.Stack;

public class ReverseStrings {
	
	public static void main(String[] args) {
	
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter a string to reverse: ");	
		String s = scanner.nextLine(); 
		
		Stack<Character> stack = new Stack<>();
		for (char c : s.toCharArray()) {
			stack.push(c);
		}
		
		StringBuilder rev = new StringBuilder();
		while(!stack.isEmpty()) {
			rev.append(stack.pop());
		}

		System.out.println("Reversed string: " + rev.toString());
		
		scanner.close();
		
	}
	
	

}
