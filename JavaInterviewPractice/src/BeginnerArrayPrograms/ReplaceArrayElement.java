package BeginnerArrayPrograms;

import java.util.Arrays;
import java.util.Scanner;

public class ReplaceArrayElement {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter array size: ");
		int n = sc.nextInt();
		
		int[] arr = new int[n];
		
		System.out.println("Enter array elements: ");
		
		for (int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}
		
		System.out.println("Original Array: " + Arrays.toString(arr));
		
		System.out.println("Enter index to replace: ");
		int index = sc.nextInt();
		
		if (index > 0 && index < n) {
			
			System.out.println("Enter new element: ");
			int newValue = sc.nextInt();
			
			arr[index] = newValue;
			
			System.out.println("Updated Array: " + Arrays.toString(arr));
		} else {
			System.out.println("Invalid Index");
		}
		sc.close();
	}
}
