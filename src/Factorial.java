import java.util.*;
public class Factorial {
    public static int calculateFact(int n){
        int i;
        int f=1;
        for(i=1;i<=n;i++){
            f=f*i;
        }
        return f;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Number for factorial = ");
        int n=sc.nextInt();
        sc.close();
        if(n>=0){
        int f=calculateFact(n);
        System.out.println("factorial is =  "+f);
       } 
       else{
        System.out.println("INVALID NUMBER");
       }


        sc.close();

    }
}
