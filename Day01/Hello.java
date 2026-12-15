public class Hello {
    public static void main(String[] args) {
        System.out.println("Hello World");
        System.out.println("Hello Java");

        int ans = multiply(5, 6);
        System.out.println(ans);
        print();
        double val1 = 4.56;
        System.out.println(val1);

    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static void print() {
        int arr[] = { 1, 2, 3, 4, 5 };
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }

    }
}
