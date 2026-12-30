package MethodsPrograms;

public class MaximumOfTwo {
	
	static int findMax(int a, int b) {
		
		if (a > b) {
			return a;
		} else {
			return b;
		}
	}

	public static void main(String[] args) {
		
		int result = findMax(25, 40);
		
		System.out.println("Maximum: " + result);
	}
}
