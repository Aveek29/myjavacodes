import java.util.*;
public class OPerator {
    public static void main(String[] args) {
        try(Scanner sc=new Scanner(System.in)){
          System.out.println("ENTER A = ");
          double a=sc.nextInt();
          System.out.println("ENTER B = ");
          double b=sc.nextInt();
          System.out.println(a+b);
          System.out.println(a*b);
          System.out.println(a-b);
          System.out.println(a%b);
          System.out.println(Math.pow(a,b));
          

        }
        
    }
    
    
}
