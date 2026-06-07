import java.util.*;
public class Calculator {
    public static void main(String[] args) {
       try( Scanner sc=new Scanner(System.in)){
        System.out.println("ENTER A = ");
        int a=sc.nextInt();
        System.out.println("ENTER B = ");
        int b=sc.nextInt();
        System.out.println("1 FOR ADIITION");
        System.out.println("2 FOR SUBTRACTION");
        System.out.println("3 FOR MULTIPLICATION");
        System.out.println("4 TO DIDVIDE");
        System.out.println("5 TO EXIT");
        System.out.println("ENTER YOUR CHOICE");
        int ch=sc.nextInt();
        int res;
        switch(ch){
            case 1 -> {
                res=a+b;
                System.out.println("RESULT IS "+res);
               }
            case 2 -> {
                res=a-b;
                System.out.println("RESULT IS"+res);
               }
            case 3 -> {
                res=a*b;
                System.out.println("RESULT IS "+res);
               }
            case 4 -> {
                res=a/b;
                System.out.println("RESULT IS "+res);
               }
            case 5 -> System.out.println("EXIT");
            default -> System.out.println("INVALID CHOICE");
        }    
        
    }
    
 }
}
