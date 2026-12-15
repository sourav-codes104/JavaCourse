import java.util.Scanner;

public class InputIssues {
    public static void main(String args[]){

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        scanner.nextLine(); //issue resolver

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.println(age);
        System.out.println(name);

        scanner.close();
    }
}
