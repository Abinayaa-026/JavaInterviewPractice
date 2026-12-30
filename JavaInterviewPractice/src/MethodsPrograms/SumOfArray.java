package MethodsPrograms;

public class SumOfArray {
	
	static int findSum(int[] arr) {
		
		int sum = 0;
		
		for (int i = 0; i < arr.length; i++) {
			
			sum = sum + arr[i];
		}
		return sum;
	}

	public static void main(String[] args) {
		
		int[] numbers = {10, 20, 30, 40, 50};
		
		int result = findSum(numbers);
		
		System.out.println("Sum of Array = " + result);
	}
}
