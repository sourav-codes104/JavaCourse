public class prog {
    public static void main(){
        int a = 34 , b = 26 ,c = 59;
        if(a>b && a>c){
            System.out.println("a is greatest: "+a);
        }
        else if(b>c && b>a){
            System.out.println("b is greatest: "+b);
        }
        else{
            System.out.println("c is greatest: "+c);
        }

        int day = 8;
        switch(day){
            case 1->System.err.println("Sunday");
            case 2->System.err.println("Monday");
            case 3->System.err.println("Tuesday");
            case 4->System.err.println("Wednesday");
            case 5->System.err.println("Thursday");
            case 6->System.err.println("Friday");
            case 7->System.err.println("Saturday");
            default->System.out.println("Invalid");
        }
    }
}
