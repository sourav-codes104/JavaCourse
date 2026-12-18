import java.util.Scanner;

public class func {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // System.out.print("Enter any number: ");
        // int num = scanner.nextInt();
        // boolean ans = isEven(num);
        // if(ans){
        // System.out.println(num+" Number is Even");
        // }else{
        // System.out.println(num+" Number is odd");
        // }

        // int num1 ,num2,num3;
        // System.out.print("Enter first number: ");
        // num1 = scanner.nextInt();
        // System.out.print("Enter second number: ");
        // num2 = scanner.nextInt();
        // System.out.print("Enter third number: ");
        // num3 = scanner.nextInt();

        // int biggest = findMaximum(num1, num2, num3);
        // System.out.println("The largest number is: "+biggest);

        // System.out.print("Enter any number: ");
        // int num = scanner.nextInt();
        // long ans = factorial(num);
        // System.out.println("The factorial of number "+num+" is: "+ans);

        // System.out.print("Enter any number: ");
        // int num = scanner.nextInt();

        // boolean ans = isPrime(num);
        // if(ans)System.out.println("Number is Prime");
        // else System.out.println("Number is not Prime");

        // System.out.print("Enter any number: ");
        // int num = scanner.nextInt();
        // int ans = reverseNum(num);
        // System.out.println("Reverse of "+num+" is "+ans);

        // int ans = calculateArea(5);
        // System.out.println(ans);
        // double ans1 = calculateArea(8.0);
        // System.out.printf("%.2f\n",ans1);
        // double ans2 = calculateArea(7,5);
        // System.out.println(ans2);

        int ans = sumOfDigits(890);
        System.out.println(ans);
        scanner.close();
    
    }

    static boolean isEven(int num) {
        Scanner scanner = new Scanner(System.in);
        scanner.close();
        return num % 2 == 0;
    }

    static int findMaximum(int first, int second, int third) {
        if (first > second && first > third) {
            return first;
        } else if (second > first && second > third) {
            return second;
        } else {
            return third;
        }
    }

    static long factorial(int num) {
        if (num == 1 || num == 0)
            return 1;
        long fact = 1;
        for (int i = 1; i <= num; i++) {
            fact *= i;
        }
        return fact;
    }

    static boolean isPrime(int num){
        boolean isprime = true;
        if(num <= 1)isprime = false;

        for(int i = 2; i*i<= num; i++){
            if(num%i==0){
                isprime = false;
                break;
            }
        }
        return isprime;
    }

    static int reverseNum(int num){
        if(num < 10){
            return num;
        }

        int rev = 0;
        while(num > 0){
            rev = rev*10+(num%10);
            num/=10;
        }
        return rev;
    }

    static int calculateArea(int side){
        return side*side;
    }

    static double calculateArea(int length, int width){
        return length*width;
    }

    static double calculateArea(double radius){
        return Math.PI*radius*radius;
    }

    static int sumOfDigits(int num){
        if(num < 10)return num;
        int sum = 0;
        while(num > 0){
            sum += num%10;
            num/=10;
        }
        return sum;
    }
}
