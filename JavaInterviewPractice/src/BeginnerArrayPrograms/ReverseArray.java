package BeginnerArrayPrograms;

import java.util.Arrays;
import java.util.Scanner;

public class ReverseArray {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter array size: ");
		int size = sc.nextInt();
		
		int[] arr = new int[size];
		
		System.out.println("Enter array elements: ");
		
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		
		// Reverse using swapping
		int start = 0;
		int end = arr.length - 1;
		
		while (start < end) {
			
			int temp = arr[start];
			arr[start] = arr[end];
			arr[end] = temp;
			
			start++;
			end--;
		}
		System.out.println("Reversed Array: " + Arrays.toString(arr));
		
		sc.close();
	}
}
