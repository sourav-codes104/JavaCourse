
import java.util.Scanner;

public class Calculatorx {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first number: ");
        double num1 = scanner.nextDouble();
        System.out.print("Enter second number: ");
        double num2 = scanner.nextDouble();

        System.out.print("Choose any operation from + - * % : ");
        char opn = scanner.next().charAt(0);
        switch (opn) {
            case '+' -> System.out.println(num1 + num2);

            case '-' -> System.out.println(num1 - num2);

            case '*' -> System.out.println(num1 * num2);

            case '/' -> System.out.println(num1 / num2);

            case '%' -> System.out.println(num1 % num2);

            default -> System.out.println("Invalid operation");

        }
        scanner.close();
    }

}
