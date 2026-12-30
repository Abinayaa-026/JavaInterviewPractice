package BeginnerArrayPrograms;

import java.util.Arrays;
import java.util.Scanner;

public class AscendingOrder {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter array size: ");
		int n = sc.nextInt();
		
		int[] arr = new int[n];
		
		System.out.println("Enter array elements: ");
		
		for (int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}
		
		// Sort array using Arrays.sort()
		Arrays.sort(arr);
		
		System.out.println("Ascending Order: ");
		
		System.out.println(Arrays.toString(arr));
		
		sc.close();
	}
}
