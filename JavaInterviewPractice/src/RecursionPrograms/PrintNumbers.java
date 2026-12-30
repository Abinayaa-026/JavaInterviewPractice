package RecursionPrograms;

import java.util.Scanner;

public class PrintNumbers {

    public static void print(int n) {

        if (n == 0) {
            return;
        }

        print(n - 1);

        System.out.print(n + " ");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        System.out.println("Numbers from 1 to " + n + ":");

        print(n);

        sc.close();
    }
}
