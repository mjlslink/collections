package collections;

import java.math.BigInteger;

public class Recursion {

	public BigInteger factorial(int n) {
		if (n == 0) {
			return BigInteger.ONE;
		} else {
			return BigInteger.valueOf(n).multiply(factorial(n - 1));
		}
	}

//	public BigInteger fibonacci(int n) {
//		if (n <= 1) {
//			return BigInteger.valueOf(n);
//		} else {
//			return fibonacci(n - 1) + fibonacci(n - 2);
//		}
//	}

	public int power(int base, int exp) {
		if (exp == 0) {
			return 1;
		} else {
			return base * power(base, exp - 1);
		}
	}
	public int gcd(int a, int b) {
		if (b == 0) {
			return a;
		} else {
			return gcd(b, a % b);
		}
	}
	public static void main(String[] args) {
		Recursion recursion = new Recursion();
		
		//System.out.println("Factorial of 500000: " + recursion.factorial(5000)); // Output: 120
	//	System.out.println("Fibonacci of 10: " + recursion.fibonacci(10)); // Output: 55
	}
}
