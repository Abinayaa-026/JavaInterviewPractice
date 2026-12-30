package TwoDimensionalArrayPrograms;

import java.util.Scanner;

public class SumOf2DArray {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter rows: ");
		int rows = sc.nextInt();
		
		System.out.println("Enter columns: ");
		int cols = sc.nextInt();
		
		int[][] arr = new int[rows][cols];
		
		int sum = 0;
		
		for (int i = 0; i < rows; i++) {
			for (int j = 0; j < cols; j++) {
				
				System.out.println("Enter elements: ");
				arr[i][j] = sc.nextInt();
				
				sum = sum + arr[i][j];
			}
		}
		System.out.println("Total Sum: " + sum);
		
		sc.close();
	}
}
