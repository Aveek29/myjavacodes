import java.util.*;
public class Conditions {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("\n 1 for HELLO\n 2 for NAMASTE\n 3 for BONJOUR \n 4 to EXIT");
        System.out.println("now enter choice");
        int ch=sc.nextInt();
        switch(ch){

         case 1:
           System.out.println("HELLO");
           break;
         case 2:
           System.out.println("NAMASTE");
           break; 
         case 3:
           System.out.println("BONJOUR");
           break;
         default:
         System.out.println("EXIT");



        }
        sc.close();
    }
    
}
