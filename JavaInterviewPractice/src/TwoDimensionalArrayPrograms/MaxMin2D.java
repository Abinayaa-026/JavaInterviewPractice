package TwoDimensionalArrayPrograms;

import java.util.Scanner;

public class MaxMin2D {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows: ");
        int rows = sc.nextInt();

        System.out.print("Enter columns: ");
        int cols = sc.nextInt();

        if (rows <= 0 || cols <= 0) {
            System.out.println("Invalid dimensions");
            sc.close();
            return;
        }

        int[][] arr = new int[rows][cols];

        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                arr[i][j] = sc.nextInt();

                if (arr[i][j] > max) {
                    max = arr[i][j];
                }

                if (arr[i][j] < min) {
                    min = arr[i][j];
                }
            }
        }

        System.out.println("Largest: " + max);
        System.out.println("Smallest: " + min);

        sc.close();
    }
}
