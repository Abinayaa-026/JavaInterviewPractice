package ThreeDimensionalArrayPrograms;

import java.util.Scanner;

public class MaxMin3D {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter layers: ");
        int layers = sc.nextInt();

        System.out.print("Enter rows: ");
        int rows = sc.nextInt();

        System.out.print("Enter columns: ");
        int cols = sc.nextInt();

        if (layers <= 0 || rows <= 0 || cols <= 0) {
            System.out.println("Invalid dimensions");
            sc.close();
            return;
        }

        int[][][] arr = new int[layers][rows][cols];

        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        for (int i = 0; i < layers; i++) {
            for (int j = 0; j < rows; j++) {
                for (int k = 0; k < cols; k++) {

                    arr[i][j][k] = sc.nextInt();

                    if (arr[i][j][k] > max) {
                        max = arr[i][j][k];
                    }

                    if (arr[i][j][k] < min) {
                        min = arr[i][j][k];
                    }
                }
            }
        }

        System.out.println("Largest Number: " + max);
        System.out.println("Smallest Number: " + min);

        sc.close();
    }
}
