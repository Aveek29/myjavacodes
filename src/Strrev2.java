import java.util.*;
public class Strrev2 {
    public static void main(String[] args) {
        try(Scanner sc=new Scanner(System.in)){
            System.out.println("ENTER A STRING = ");
            StringBuilder a=new StringBuilder(sc.nextLine());
            System.out.println("STRING BEFORE REVERSE \n"+a);
            for(int i=0;i<a.length()/2;i++){
                
                int front=i;
                int back=a.length()-1-i;
                
                char first=a.charAt(front);
                char last=a.charAt(back);
                
                a.setCharAt(front,last);
                a.setCharAt(back,first);

            }
            System.out.println("AFTER REVERSE \n"+a);

        }
    }
    
}
