package MethodsPrograms;

public class MinimumOfTwo {
	
	static int findMin(int a, int b) {
		
		if (a < b) {
			return a;
		} else {
			return b;
		}
	}

	public static void main(String[] args) {
		
		int result = findMin(25, 40);
		
		System.out.println("Minimum = " + result);
	}
}
