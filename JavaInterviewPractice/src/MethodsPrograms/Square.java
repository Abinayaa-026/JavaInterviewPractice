package MethodsPrograms;

public class Square {
	
	static int findSquare(int num) {
		
		return num * num;
	}

	public static void main(String[] args) {
		
		int result = findSquare(5);
		
		System.out.println("Square: " + result);
	}
}
