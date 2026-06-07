import java.util.*;
public class Fiboo {
    public static int calculateFibbo(int n){

        if(n==1||n==0){
            return 1;

        }
        else {
            return (calculateFibbo(n-1)+calculateFibbo(n-2));
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter terimination number");
        int n=sc.nextInt();
        int i;
        sc.close();
        System.out.println("0");
        for(i=0;i<n-1;i++){
          System.out.println(calculateFibbo(i));
        }
        sc.close();
    }
    
}
