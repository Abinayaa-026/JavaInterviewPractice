package BeginnerArrayPrograms;

import java.util.Scanner;
import java.util.Arrays;

public class CopyArray {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter array size: ");
		int size = sc.nextInt();
		
		int[] arr1 = new int[size];
		int[] arr2 = new int[size];
		
		System.out.println("Enter array elements: ");
		
		for (int i = 0; i < arr1.length; i++) {
			arr1[i] = sc.nextInt();
		}
		
		// Copy elements
		for (int i = 0; i < arr1.length; i++) {
			arr2[i] = arr1[i];
		}
		
		System.out.println("Original Array: " + Arrays.toString(arr1));
		System.out.println("Copied Array: " + Arrays.toString(arr2));
		
		sc.close();
	}
}
