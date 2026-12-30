package MethodOverloadingPrograms;

import java.util.Scanner;

public class ReverseString {

    public static void reverse(String str) {

        String rev = "";

        for (int i = str.length() - 1; i >= 0; i--) {

            rev = rev + str.charAt(i);
        }

        System.out.println("Reversed String: " + rev);
    }

    public static void reverse(StringBuilder str) {

        str.reverse();

        System.out.println("Reversed StringBuilder: " + str);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String str1 = sc.nextLine();

        System.out.print("Enter second string: ");
        String str2 = sc.nextLine();

        reverse(str1);

        StringBuilder sb = new StringBuilder(str2);

        reverse(sb);

        sc.close();
    }
}
