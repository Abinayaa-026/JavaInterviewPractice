package MethodOverloadingPrograms;

import java.util.Scanner;

public class MixedDataType {

    public static void display(int id, String name) {

        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    }

    public static void display(String name, int age) {

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public static void display(int id, String name, double salary) {

        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }

    public static void display(String name, double salary, boolean status) {

        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("Status: " + status);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();

        System.out.print("Enter Status (true/false): ");
        boolean status = sc.nextBoolean();

        System.out.println("\nEmployee Details:");

        display(id, name);

        System.out.println();

        display(name, age);

        System.out.println();

        display(id, name, salary);

        System.out.println();

        display(name, salary, status);

        sc.close();
    }
}
