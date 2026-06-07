import java.util.*;
public class Recursion3{
    public static void printNumSum(int n ,int sum,int i) {
        if(i==(n+1)){
            System.out.println("SUM = "+sum);
            return ;
        }
        sum+=i;
        printNumSum(n,sum,i+1);
        
        
        

        
    }
    public static void main(String[] args) {
        try(Scanner sc=new Scanner(System.in)){
            System.out.println("enter termination number = ");
            int n=sc.nextInt();
            int sum=0;
            int i=1;
            printNumSum(n,sum,i);
            
        }
    }
}