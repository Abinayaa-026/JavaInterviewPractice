package MathFunctionsPrograms;

public class BasicMathPractice {

    public static void main(String[] args) {

        // 1. abs() - Returns the absolute value of a number
        // Syntax: Math.abs(number);

        int num1 = -25;
        int result1 = Math.abs(num1);

        System.out.println("1. Absolute Value: " + result1);


        // 2. max() - Returns the maximum value between two numbers
        // Syntax: Math.max(a, b);

        int a = 10;
        int b = 20;

        int result2 = Math.max(a, b);

        System.out.println("2. Maximum Value: " + result2);


        // 3. min() - Returns the minimum value between two numbers
        // Syntax: Math.min(a, b);

        int result3 = Math.min(a, b);

        System.out.println("3. Minimum Value: " + result3);


        // 4. sqrt() - Returns the square root of a number
        // Syntax: Math.sqrt(number);

        double num2 = 64;

        double result4 = Math.sqrt(num2);

        System.out.println("4. Square Root: " + result4);


        // 5. cbrt() - Returns the cube root of a number
        // Syntax: Math.cbrt(number);

        double num3 = 125;

        double result5 = Math.cbrt(num3);

        System.out.println("5. Cube Root: " + result5);


        // 6. pow() - Returns the base raised to the exponent
        // Syntax: Math.pow(base, exponent);

        double base = 2;
        double exponent = 5;

        double result6 = Math.pow(base, exponent);

        System.out.println("6. Power: " + result6);


        // 7. round() - Rounds a decimal to the nearest integer
        // Syntax: Math.round(number);

        double num4 = 4.7;

        long result7 = Math.round(num4);

        System.out.println("7. Rounded Value: " + result7);


        // 8. ceil() - Rounds a decimal value upward
        // Syntax: Math.ceil(number);

        double num5 = 4.2;

        double result8 = Math.ceil(num5);

        System.out.println("8. Ceiling Value: " + result8);


        // 9. floor() - Rounds a decimal value downward
        // Syntax: Math.floor(number);

        double num6 = 4.8;

        double result9 = Math.floor(num6);

        System.out.println("9. Floor Value: " + result9);


        // 10. random() - Generates a random decimal from 0.0 to less than 1.0
        // Syntax: Math.random();

        double result10 = Math.random();

        System.out.println("10. Random Number: " + result10);

    }
}
