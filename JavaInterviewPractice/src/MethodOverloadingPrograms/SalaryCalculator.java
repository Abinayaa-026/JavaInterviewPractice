package MethodOverloadingPrograms;

import java.util.Scanner;

public class SalaryCalculator {
	
	public static void salary(double basic) {
		System.out.println("Basic Salary: " + basic);
	}
	
	public static void salary(double basic, double hra) {
		System.out.println("Salary with HRA: " + (basic + hra));
	}
	
	public static void salary(double basic, double hra, double da) {
		System.out.println("Gross Salary: " + (basic + hra + da));
	}

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Basic Salary: ");
		double basic = sc.nextDouble();
		
		System.out.println("Enter HRA: ");
		double hra = sc.nextDouble();
		
		System.out.println("Enter DA: ");
		double da = sc.nextDouble();
		
		salary(basic);
		salary(basic, hra);
		salary(basic, hra, da);
	}
}
