package Operators;

public class AssignmentOperators {
	public static void main(String[] args) {
		
		int a = 10;
		
		System.out.println("Initial: " + a);
		
		a += 5;
		System.out.println("Addition Assignment: " + a);
		
		a -= 3;
		System.out.println("Subtraction Assignment: " + a);
		
		a *= 2;
		System.out.println("Multiplication Assignment: " + a);
		
		a /= 4;
		System.out.println("Division Assignment: " + a);
		
		a %= 3;
		System.out.println("Modulus Assignment: " + a);
		}
}
