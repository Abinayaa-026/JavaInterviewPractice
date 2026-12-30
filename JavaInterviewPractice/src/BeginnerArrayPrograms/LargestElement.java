package BeginnerArrayPrograms;
import java.util.Scanner;

public class LargestElement {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter array size: ");
		int size = sc.nextInt();
		
		if (size <= 0) {
			System.out.println("Array size must be positive.");
			sc.close();
			return;
		}
		
		int[] arr = new int[size];
		
		System.out.println("Enter array elements:");
		
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		
		// Assume first element is largest
		int largest = arr[0];
		
		for (int i = 1; i < arr.length; i++) {
			
			if (arr[i] > largest) {
				largest = arr[i];
			}
		}
		System.out.println("Largest Element: " + largest);
		sc.close();
	}
}
