import java.util.*;
public class Recursion7{
    public static int calculatePow(int x,int n){
        

        if(x==0){
           
            return 0;
        }
        if(n==0){
            
            return 1;
        }
       
        
        
        if(n%2==0){
            
            return (calculatePow(x,n/2)*calculatePow(x,n/2));
        }
        
        
        
        else{
            
            return (calculatePow(x,n/2)*calculatePow(x,n/2) *x);

        }
        
    }
    public static void main(String[] args) {
        try(Scanner sc=new Scanner(System.in)){
            System.out.println("ENTER NUMBER FOR POWER = ");
            int x=sc.nextInt();
            System.out.println("ENTER ITS POWER = ");
            int n=sc.nextInt();
            int ans=calculatePow(x,n);
            System.out.println("RESULT = "+ans);
        }
    }
}
