package MethodOverloadingPrograms;

import java.util.Scanner;

public class LeapYear {
	
	public static void checkYear(int year) {
		
		if (year % 400 == 0 || year % 4 == 0 && year % 100 != 0) {
			
			System.out.println(year + " is a Leap Year");
		} else {
			System.out.println(year + " is Not a Leap Year");
		}
	}
	
	public static void checkYear(int year1, int year2) {
		
		checkYear(year1);
		checkYear(year2);
	}

	public static void main(String[] args) {
		
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter first year: ");
		int year1 = sc.nextInt();
		
		System.out.println("Enter second year: ");
		int year2 = sc.nextInt();
		
		checkYear(year1);
		checkYear(year2);
	}
}
