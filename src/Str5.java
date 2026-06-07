import java.util.*;
public class Str5 {
    public static void main(String[] args) {
        try(Scanner sc=new  Scanner(System.in)){
            System.out.println("enter");
            StringBuilder a=new StringBuilder(sc.nextLine());
            System.out.println(a);
            System.out.println( a.charAt(0));
            
            
            a.setCharAt(0,'t');
            System.out.println(a);
            
            
            a.insert(4,'a');
            System.out.println(a);
            
            a.delete(1,a.length());
            System.out.println(a);
            
            
            a.append("abc"); 
            System.out.println(a);
            a.append('a');
            System.out.println(a);
            
            
            

        }
    }
    
}
