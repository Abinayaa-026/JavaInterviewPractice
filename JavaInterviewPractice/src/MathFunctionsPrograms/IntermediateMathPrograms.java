package MathFunctionsPrograms;

public class IntermediateMathPrograms {

    public static void main(String[] args) {

        // 11. Largest of three numbers - Math.max()
        int a = 25, b = 85, c = 45;
        int largest = Math.max(a, Math.max(b, c));
        System.out.println("11. Largest: " + largest);

        // 12. Smallest of three numbers - Math.min()
        int smallest = Math.min(a, Math.min(b, c));
        System.out.println("12. Smallest: " + smallest);

        // 13. Square of a number - Math.pow()
        int num1 = 6;
        double square = Math.pow(num1, 2);
        System.out.println("13. Square: " + square);

        // 14. Cube of a number - Math.pow()
        int num2 = 4;
        double cube = Math.pow(num2, 3);
        System.out.println("14. Cube: " + cube);

        // 15. Hypotenuse - Math.sqrt()
        // Formula: sqrt(a² + b²)
        double side1 = 3, side2 = 4;
        double hypotenuse = Math.sqrt(
            Math.pow(side1, 2) + Math.pow(side2, 2)
        );
        System.out.println("15. Hypotenuse: " + hypotenuse);

        // 16. Circle area - Math.PI
        // Formula: PI * radius²
        double radius = 5;
        double area = Math.PI * Math.pow(radius, 2);
        System.out.println("16. Circle Area: " + area);

        // 17. Circle circumference - Math.PI
        // Formula: 2 * PI * radius
        double circumference = 2 * Math.PI * radius;
        System.out.println("17. Circumference: " + circumference);

        // 18. Random number between 1 and 100 - Math.random()
        int randomNumber = (int)(Math.random() * 100) + 1;
        System.out.println("18. Random Number: " + randomNumber);

        // 19. Random 4-digit OTP - Math.random()
        int otp = 1000 + (int)(Math.random() * 9000);
        System.out.println("19. 4-Digit OTP: " + otp);

        // 20. Distance between two points - Math.sqrt()
        // Formula: sqrt((x2-x1)² + (y2-y1)²)
        double x1 = 2, y1 = 3;
        double x2 = 5, y2 = 7;

        double distance = Math.sqrt(
            Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2)
        );
        System.out.println("20. Distance: " + distance);
    }
}
