import java.util.*;
public class Recursion4 {
    public static int calculateFact(int n) {
        if(n==1||n==0){
            return 1;
        }
        else{
            return(n*calculateFact(n-1));
        }
        
    }
    public static void main(String[] args) {
        try(Scanner sc=new Scanner(System.in)){
            System.out.println("ENTER NUMBER FOR FACTORIAL = ");
            int n=sc.nextInt();
            int cal=calculateFact(n);
            System.out.println("FACTORIAL =  "+cal);


        }
    }
    
}
