import java.util.Scanner;

public class array {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] rollno = new int[4];
        // rollno[0] = 101;
        // rollno[1] = 102;
        // rollno[2] = 103;

        // System.out.println(rollno[2]);
        for (int i = 0; i < rollno.length; i++) {
            System.out.print("Enter number at index " +i+": ");
            rollno[i] = scanner.nextInt();
        }
        for (int i = 0; i <= rollno.length; i++) {
            System.out.println("Number at index: "+i+" is: "+rollno[i]);
        }
        scanner.close();
    }
}
