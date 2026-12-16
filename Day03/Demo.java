import java.util.Scanner;
public class Demo{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Your name: ");
        String name = scanner.nextLine();

        System.out.println("------------------------");

        System.out.println("Hello how are you feeling mr "+name+"!!");

        System.out.println("Enter any character : ");
        char letter = scanner.nextLine().charAt(0);

        System.err.println("-------------------------");
        System.out.println("what a shitty ass character : "+letter);

        scanner.close();
    }
}

/*
Data Type	                      Scanner Method
int	                              scanner.nextInt()
float	                          scanner.nextFloat()
double	                          scanner.nextDouble()
long	                          scanner.nextLong()
boolean	                          scanner.nextBoolean()
char	                          scanner.next().charAt(0)
String (one word)	              scanner.next()
String (full line)	              scanner.nextLine()
*/