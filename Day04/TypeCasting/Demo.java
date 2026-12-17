public class Demo{
    public static void main(StringDT[] args){
        //1. Implicit or Widening Casting
        int weight = 63;
        double weightAcc = weight;
        System.out.println(weight);
        System.out.println(weightAcc);

        //2 Explicit or Narrowing Casting
        double heightAcc = 6.02;
        int height = (int) heightAcc;

        System.out.println(height);
    }
}