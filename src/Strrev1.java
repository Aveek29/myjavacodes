import java.util.*;
public class Strrev1 {
    public static void main(String[] args) {
        try(Scanner sc=new Scanner(System.in)){
            System.out.println("ENTER STRING = ");
            StringBuilder a=new StringBuilder(sc.nextLine());
            System.out.println("BEFORE REVERSE \n"+a);
            int i;
            StringBuilder rev=new StringBuilder("");
            for(i=a.length()-1;i>=0;i--){
                 rev.append(a.charAt(i));
                
                
            }
            System.out.println("after reverse \n"+rev);


    
        }
    }
    
}
