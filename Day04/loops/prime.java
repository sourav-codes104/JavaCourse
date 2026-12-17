import java.util.Scanner;

public class prime {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter any numer: ");
        int num = scanner.nextInt();
        boolean isPrime = true;

        if(num <= 1){
            isPrime = false;
        }

        
        for (int i = 2; i * i <= num; i++){
            if (num % i == 0) {
                isPrime = false;
                break;
            }
        }
        if (isPrime) {
            System.out.println("It is a prime number: " + num);
        } else {
            System.out.println("Not prime " + num);
        }
        scanner.close();
    }
}
