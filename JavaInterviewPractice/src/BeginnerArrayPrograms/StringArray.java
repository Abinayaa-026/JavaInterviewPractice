package BeginnerArrayPrograms;

import java.util.Arrays;
import java.util.Scanner;

public class StringArray {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter number of names: ");
		int n = sc.nextInt();
		
		String[] names = new String[n];
		
		// Get String Values
		System.out.println("Enter names: ");
		
		for (int i = 0; i < n; i++) {
			names[i] = sc.next();
		}
		
		// Display String array
		System.out.println("String Array: ");
		
		for (int i = 0; i < n; i++) {
			System.out.println(names[i]);
		}
		
		// Display using Arrays.toString()
		System.out.println("Array Repreentation: " + Arrays.toString(names));
		
		sc.close();
	}
}
