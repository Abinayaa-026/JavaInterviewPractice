package MethodsPrograms;

public class Cube {
	
	static int findCube(int num) {
		
		return num * num * num;
	}

	public static void main(String[] args) {
		
		int result = findCube(3);
		
		System.out.println("Cube: " + result);
	}
}
