
import java.util.*;
public class Recursion20 {
    public static int countNumberOfGuest(int n){
        if(n<=1){
            return 1;
        }
        
        
        int singleEntry=countNumberOfGuest(n-1);
        
         
        int pairEntry=(n-1)*countNumberOfGuest(n-2);
        return(singleEntry+pairEntry);
    }
    public static void main(String[] args) {
        try(Scanner sc=new Scanner(System.in)){
            System.out.println("ENTER NUMBER OF WAYS =  ");
            int n=sc.nextInt();
            int numberOfWays=countNumberOfGuest(n);
            System.out.println("NUMBER OF WAYS IN WHICH"+" WE CAN INVITE "+n +" GUEST IN SINGLE OR PAIRS = "+numberOfWays);

        }
    }
    
}
