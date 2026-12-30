package TwoDimensionalArrayPrograms;

import java.util.Scanner;

public class EvenOdd2D {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows: ");
        int rows = sc.nextInt();

        System.out.print("Enter columns: ");
        int cols = sc.nextInt();

        int[][] arr = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        System.out.println("Even Numbers:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                if (arr[i][j] % 2 == 0) {
                    System.out.println(arr[i][j]);
                }
            }
        }

        System.out.println("Odd Numbers:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                if (arr[i][j] % 2 != 0) {
                    System.out.println(arr[i][j]);
                }
            }
        }

        sc.close();
    }
}
