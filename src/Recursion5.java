import java.util.*;
public class Recursion5 {
    public static void calculateFibbo(int a,int b,int n) {
        if(n==0){
            return;
        }
        int c=a+b;
        System.out.print(c+"  ");
        calculateFibbo(b,c,n-1);


        
    }
     public static void main(String[] args) {
        try(Scanner sc=new Scanner(System.in)){
            int a=0;
            int b=1;
            System.out.println("ENTER TERMINATION NUMBER = ");
            int n =sc.nextInt();
            System.out.print(a+"  ");
            System.out.print(b+"  ");
            calculateFibbo(a,b,n-2);
            

        }
        
    }
}
