package BeginnerArrayPrograms;

import java.util.Scanner;
import java.util.Arrays;

public class SortArray {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter array size: ");
		int size = sc.nextInt();
		
		int[] arr = new int[size];
		
		System.out.println("Enter array elements: ");
		
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		
		// Sorting using nested for loop
		for (int i =0; i <arr.length - 1; i++) {
			
			for (int j = i + 1; j <arr.length; j++) {
				
				if (arr[i] > arr[j]) {
					
					int temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}
		System.out.println("Ascending Order: " + Arrays.toString(arr));
		
		sc.close();
	}
}
