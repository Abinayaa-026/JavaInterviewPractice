package MethodOverloadingPrograms;

import java.util.Scanner;

public class AreaCalculation {

    public static void area(int side) {
        System.out.println("Area of Square: " + (side * side));
    }

    public static void area(int length, int breadth) {
        System.out.println("Area of Rectangle: " + (length * breadth));
    }

    public static void area(double radius) {
        System.out.println("Area of Circle: " +
                (3.14 * radius * radius));
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter square side: ");
        int side = sc.nextInt();

        System.out.print("Enter rectangle length: ");
        int length = sc.nextInt();

        System.out.print("Enter rectangle breadth: ");
        int breadth = sc.nextInt();

        System.out.print("Enter circle radius: ");
        double radius = sc.nextDouble();

        area(side);
        area(length, breadth);
        area(radius);

        sc.close();
    }
}
