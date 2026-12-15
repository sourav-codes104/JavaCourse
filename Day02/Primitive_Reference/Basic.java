public class Basic {
    public static void main(String[] args){
        /* 
        int a = 76;
        int b = 76;
        System.out.println(a==b);

        String word1 = "Sourav";
        String word2 = "Singh";
        System.out.println(word1==word2);

        String b1 = new String("Sourav");
        String b2 = new String("Sourav");
        System.out.println(b2==b1);
        */

        //Primitive data types : simple value stored directly in stack memory
        /*
        int
        float double
        char
        boolean
        */



        int age = 23;
        System.out.println("My age is : "+age);

        double beerPrice = 19.00;
        System.out.println("This beer will cost you : $"+beerPrice);

        boolean isAdult = true;
        if(isAdult)System.out.println("Elligible to vote");
        else System.err.println("Not elligible");


        /*
        Reference data types : memory address(stack) that points to
                               the heap.
        */
       /*
       1.String
       2.Array
       3.Object
       */

       String name = "Sourav Singh";
       System.out.println("Hello "+name);
       String favtFood = "Cheese Burger";
       System.out.println("My favorite food is "+favtFood);
    }    
}
