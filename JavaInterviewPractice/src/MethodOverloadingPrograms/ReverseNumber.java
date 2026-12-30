package MethodOverloadingPrograms;

import java.util.Scanner;

public class ReverseNumber {
	
	public static void reverse(int num) {
		
		int rev = 0;
		
		while (num != 0) {
			
			int digit = num % 10;
			rev = rev * 10 + digit;
			num = num / 10;
		}
		System.out.println("Reversed Number: " + rev);
	}
	
	public static void reverse(long num) {
		
		long rev = 0;
		
		while (num != 0) {
			
			long digit = num % 10;
			rev = rev * 10 + digit;
			num = num / 10;
		}
		System.out.println("Reversed Long Number: " + rev);
	}

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter integer number: ");
		int num1 = sc.nextInt();
		
		System.out.println("Enter long number: ");
		long num2 = sc.nextInt();
		
		reverse(num1);
		reverse(num2);
		
		sc.close();
	}
}
