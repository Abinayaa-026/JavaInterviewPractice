package MethodOverloadingPrograms;

import java.util.Scanner;

public class DifferentDataTypes {
	
	public static void display(int a) {
		System.out.println("Integer: " + a);
		}
	
	public static void display(double a) {
		System.out.println("Double: " + a);
	}
	
	public static void display(float a) {
        System.out.println("Float: " + a);
    }

    public static void display(char a) {
        System.out.println("Character: " + a);
    }

    public static void display(String a) {
        System.out.println("String: " + a);
    }

    public static void display(boolean a) {
        System.out.println("Boolean: " + a);
    }

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Integer: ");
		int a = sc.nextInt();
		
		System.out.println("Enter double: ");
		double b = sc.nextDouble();
		
		System.out.println("Enter float: ");
		float c = sc.nextFloat();
		
		System.out.println("Enter character: ");
		char d = sc.next().charAt(0);
		
		sc.nextLine();
		
		System.out.println("Enter String: ");
		String e = sc.nextLine();
		
		System.out.println("Enter boolean: ");
		boolean f = sc.nextBoolean();
		
		display(a);
		display(b);
		display(c);
		display(d);
		display(e);
		display(f);
		
		sc.close();	
	}
}
