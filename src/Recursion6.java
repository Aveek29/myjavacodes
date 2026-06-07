import java.util.*;
public class Recursion6 {
    public static int calculatePow(int x,int n){
        

        if(x==0){
            return 0;
        }
        if(n==0){
            return 1;
        }
        int calpm1=calculatePow(x,n-1); 
        int xpow=x*calpm1;
        return xpow;

    }
    public static void main(String[] args) {
        try(Scanner sc=new Scanner(System.in)){
            System.out.println("ENTER NUMBER FOR POWER");
            int x=sc.nextInt();
            System.out.println("ENTER ITS POWER");
            int n=sc.nextInt();
            int ans=calculatePow(x,n);
            System.out.println("ANSWER = "+ans);
        }
    }
}
