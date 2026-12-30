package MethodsPrograms;

public class Factorial {
	
	static int findFactorial(int num) {
		
		int fact = 1;
		
		for (int i = 1; i <= num; i++) {
			
			fact = fact * i;
		}
		return fact;
	}

	public static void main(String[] args) {
		
		int result = findFactorial(5);
		
		System.out.println("Factorial = " + result);
	}
}
