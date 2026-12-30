package MathFunctionsPrograms;

public class InterviewMathPractice {

    public static void main(String[] args) {

        // 21. Check whether a number is a perfect square
        // Math.sqrt() - Returns square root
        int num = 49;
        int root = (int)Math.sqrt(num);

        if (num >= 0 && root * root == num) {
            System.out.println("21. Perfect Square");
        } else {
            System.out.println("21. Not a Perfect Square");
        }

        // 22. Square root without Math.sqrt()
        // Newton's method
        double number = 25;
        double guess = number;

        if (number == 0) {
            guess = 0;
        } else {
            for (int i = 1; i <= 100; i++) {
                guess = (guess + number / guess) / 2;
            }
        }

        System.out.println("22. Square Root: " + guess);

        // 23. Power without Math.pow()
        double base = 2;
        int exponent = 5;
        double power = 1;

        for (int i = 1; i <= exponent; i++) {
            power = power * base;
        }

        System.out.println("23. Power: " + power);

        // 24. Nearest integer of a decimal number
        // Math.round() - Rounds to nearest integer
        double decimal = 8.7;
        long nearest = Math.round(decimal);
        System.out.println("24. Nearest Integer: " + nearest);

        // 25. Absolute difference between two numbers
        // Math.abs() - Returns absolute value
        int a = 35, b = 80;
        int difference = Math.abs(a - b);
        System.out.println("25. Absolute Difference: " + difference);

        // 26. Hypotenuse using Pythagoras theorem
        // Formula: sqrt(a² + b²)
        double sideA = 5, sideB = 12;

        double hypotenuse = Math.sqrt(
            Math.pow(sideA, 2) + Math.pow(sideB, 2)
        );

        System.out.println("26. Hypotenuse: " + hypotenuse);

        // 27. Generate 6-digit random OTP
        // Math.random() - Generates random decimal
        int otp = 100000 + (int)(Math.random() * 900000);
        System.out.println("27. 6-Digit OTP: " + otp);

        // 28. Triangle area using Heron's formula
        // s = (a+b+c)/2
        // Area = sqrt(s(s-a)(s-b)(s-c))
        double a1 = 5, b1 = 6, c1 = 7;
        double s = (a1 + b1 + c1) / 2;

        double area = Math.sqrt(
            s * (s - a1) * (s - b1) * (s - c1)
        );

        System.out.println("28. Heron's Area: " + area);

        // 29. Compound interest using Math.pow()
        // Amount = P * (1 + R/100)^T
        // CI = Amount - Principal
        double principal = 10000;
        double rate = 5;
        int time = 2;

        double amount = principal *
            Math.pow(1 + rate / 100, time);

        double compoundInterest = amount - principal;

        System.out.println("29. Amount: " + amount);
        System.out.println("29. Compound Interest: " + compoundInterest);

        // 30. Distance between two coordinates
        // Formula: sqrt((x2-x1)² + (y2-y1)²)
        double x1 = 1, y1 = 2;
        double x2 = 4, y2 = 6;

        double distance = Math.sqrt(
            Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2)
        );

        System.out.println("30. Coordinate Distance: " + distance);
    }
}
