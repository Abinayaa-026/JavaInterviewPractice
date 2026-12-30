package BeginnerArrayPrograms;
import java.util.Scanner;

public class PrintArray {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		// Get array size
		System.out.println("Enter array size: ");
		int size = sc.nextInt();
		
		// Create array
		int[] arr = new int[size];
		
		// Get array elements
		System.out.println("Enter array elements");
		
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		
		// Print array elements
		System.out.println("Array Elements: ");
		
		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);
		}
		sc.close();
	}
}
