package ThreeDimensionalArrayPrograms;

import java.util.Scanner;

public class SumOf3DArray {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter layers: ");
        int layers = sc.nextInt();

        System.out.print("Enter rows: ");
        int rows = sc.nextInt();

        System.out.print("Enter columns: ");
        int cols = sc.nextInt();

        int[][][] arr = new int[layers][rows][cols];

        int sum = 0;

        for (int i = 0; i < layers; i++) {
            for (int j = 0; j < rows; j++) {
                for (int k = 0; k < cols; k++) {

                    arr[i][j][k] = sc.nextInt();

                    sum += arr[i][j][k];
                }
            }
        }

        System.out.println("Total Sum: " + sum);

        sc.close();
    }
}
