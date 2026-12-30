package BeginnerArrayPrograms;

import java.util.Scanner;

public class LinearSearch {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter array size: ");
		int size = sc.nextInt();
		
		int[] arr = new int[size];
		
		System.out.println("Enter array elements: ");	
		
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		
		System.out.println("Enter element to search: ");
		int key = sc.nextInt();
		
		boolean found = false;
		
		for (int i = 0; i < arr.length; i++) {
			
			if (arr[i] == key) {
				System.out.println("Element Found at Index: " + i);
				found = true;
				break;
			}
		}
		if (!found) {
			System.out.println("Element Not Found");
		}
		sc.close();
	}
}
