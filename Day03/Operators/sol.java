import java.util.Scanner;

public class sol {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Calculation();
        // System.out.println(Largest());

        scanner.close();
    }

    static void Calculation() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first number : ");
        double num1 = scanner.nextDouble();

        System.out.print("Enter second number : ");
        double num2 = scanner.nextDouble();

        System.out.println("----------------");

        System.out.println("Addition : " + (num1 + num2));
        System.out.println("Subtraction : " + (num1 - num2));
        System.out.println("Multiplication : " + (num1 * num2));
        System.out.printf("Division : %.2f\n", (num1 / num2));
        System.out.println("Modulo : " + (num1 % num2));

        scanner.close();
    }

    static double Largest() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first number : ");
        double num1 = scanner.nextDouble();

        System.out.print("Enter second number : ");
        double num2 = scanner.nextDouble();
        double max = num1 > num2 ? num1 : num2;
        scanner.close();
        return max;
    }
}