package LoopingStatements;

public class ReverseNumber {
	public static void main(String[] args) {
		
		int n = 1234;
		int reverse = 0;
		
		while (n != 0) {
			
			int digit = n % 10; // Extract the last digit
			reverse = reverse * 10 + digit; // Reverse the digit
			n = n / 10; // Remove the last digit
		}
		System.out.println("Reverse = " + reverse);
	}
}
