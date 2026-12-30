package ThreeDimensionalArrayPrograms;

import java.util.Scanner;

public class Search3DArray {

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

        System.out.println("Enter elements:");

        for (int i = 0; i < layers; i++) {
            for (int j = 0; j < rows; j++) {
                for (int k = 0; k < cols; k++) {
                    arr[i][j][k] = sc.nextInt();
                }
            }
        }

        System.out.print("Enter element to search: ");
        int search = sc.nextInt();

        boolean found = false;

        for (int i = 0; i < layers; i++) {
            for (int j = 0; j < rows; j++) {
                for (int k = 0; k < cols; k++) {

                    if (arr[i][j][k] == search) {

                        System.out.println("Element Found!");
                        System.out.println("Layer: " + i);
                        System.out.println("Row: " + j);
                        System.out.println("Column: " + k);

                        found = true;
                    }
                }
            }
        }

        if (!found) {
            System.out.println("Element Not Found");
        }

        sc.close();
    }
}
