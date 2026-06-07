import java.util.*;
public class Gcd {
    public static int calculateGcd(int x,int y){
      int gcd =0; 
      int i;
      for(i=1;(i<=x &&i<=y);i++){
        if(x%i==0 && y%i==0){
            gcd=i;
        }
        

      }
      return gcd;

     
        

    } 
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 1 number = ");
        int a=sc.nextInt();
        System.out.println("enter 2 number ");
        int b=sc.nextInt();
        sc.close();
        int  gcd=calculateGcd(a,b);
        System.out.println("GCD IS = "+gcd);
        sc.close();
    }
}

