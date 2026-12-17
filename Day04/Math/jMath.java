public class jMath{
    public static void main(){
        int a = 25, b = 36;
        int c = Math.max(a, b);
        System.err.println(c);
        int d = Math.min(a,b);
        System.out.println(d);

        double e = Math.sqrt(a);
        System.err.println(e);

        int p = 4;
        double f = Math.pow(3, p);
        System.out.println(f);

        int val = -7;
        System.err.println(Math.abs(val));

        double  num1 = 6.53 ,num2 = 7.50;
        System.err.println(Math.round(num1));
        System.out.println(Math.round(num2));

        System.err.println(Math.floor(num1));
        System.err.println(Math.ceil(num1));
    }
}