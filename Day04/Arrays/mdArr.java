import java.util.Scanner;

public class mdArr {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] array = new int[3][4];
        int n = array.length;
        int m = array[0].length;

        System.out.println("Enter array elements row wise: ");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                array[i][j] = scanner.nextInt();
            }
        }
        System.out.println("-----------------------");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(array[i][j]);
                System.out.print(" ");
            }
            System.out.print("\n");
        }
        scanner.close();
    }
}