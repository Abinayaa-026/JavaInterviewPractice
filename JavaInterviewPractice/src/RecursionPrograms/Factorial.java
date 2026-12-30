package RecursionPrograms;

import java.util.Scanner;

public class Factorial {

    public static int factorial(int n) {

        if (n == 0 || n == 1) {
            return 1;
        }

        return n * factorial(n - 1);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        if (n < 0) {

            System.out.println("Factorial is not defined for negative numbers.");

        } else {

            int result = factorial(n);

            System.out.println("Factorial of " + n + ": " + result);
        }

        sc.close();
    }
}
