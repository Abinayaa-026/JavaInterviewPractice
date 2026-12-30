package BeginnerArrayPrograms;

import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class DescendingOrder {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter array size: ");
		int n = sc.nextInt();
		
		Integer[] arr = new Integer[n];
		
		System.out.println("Enter array elements: ");
		
		for (int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}
		
		// Sort in descending order
		Arrays.sort(arr, Collections.reverseOrder());
		
		System.out.println("Descending Order: ");
		
		System.out.println(Arrays.toString(arr));
		
		sc.close();
	}
}
