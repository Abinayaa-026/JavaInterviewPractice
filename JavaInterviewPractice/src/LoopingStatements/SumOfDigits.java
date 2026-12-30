package LoopingStatements;

public class SumOfDigits {

	public static void main(String[] args) {
		
		int n = 1234;
		int sum = 0;
		
		while (n != 0) {
			int digit = n % 10; // Extract the last digit
			sum = sum + digit; // Add the extracted digit to the total sum
			n = n / 10; // Remove the last digit
		}
		System.out.println("Sum = " + sum);
	}
}
