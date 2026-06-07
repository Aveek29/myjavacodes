import java.util.*;
public class Primefact{
    public static void checkPrime(int n){
        int i;
        int count = 0;
        for(i=1;i<=n;i++){
            if(n%i==0){
                count=count+1;
            }

        }
        if(count==2){
            System.out.println(n+"  "+"is a prime number");
        }   else{
            System.out.println("not a prime number");
           
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter number to check prime ");
        int n=sc.nextInt();
        sc.close();
        checkPrime(n);
        sc.close();
    }
    
}
