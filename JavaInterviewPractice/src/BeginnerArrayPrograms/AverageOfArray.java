package BeginnerArrayPrograms;

import java.util.Scanner;

public class AverageOfArray {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter array size: ");
		int size = sc.nextInt();
		
		if (size <= 0) {
			System.out.println("Array size must be positive");
			sc.close();
			return;
		}
		
		int[] arr = new int[size];
		
		System.out.println("Enter array elements: ");
		
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		
		int sum = 0;
		
		for (int i = 0; i < arr.length; i++) {
			sum = sum + arr[i];
		}
		
		// Convert to double to get decimal average
		double average = (double) sum / arr.length;
		
		System.out.println("Sum: " + sum);
		System.out.println("Average: " + average);
		
		sc.close();
	}
}
