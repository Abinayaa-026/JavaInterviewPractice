package MethodOverloadingPrograms;

import java.util.Scanner;

public class MultiplaicationTable {

    public static void table(int num) {

        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " x " + i + " = " + (num * i));
        }
    }

    public static void table(int num, int limit) {

        for (int i = 1; i <= limit; i++) {
            System.out.println(num + " x " + i + " = " + (num * i));
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int num = sc.nextInt();

        System.out.print("Enter table limit: ");
        int limit = sc.nextInt();

        table(num);
        table(num, limit);

        sc.close();
    }
}
