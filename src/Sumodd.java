import java.util.*;
public class Sumodd {
    public static void printSum(int n){
        int i;
        int sum=0;
        for(i=1;i<=n;i++){
            if(i%2!=0){
                sum=sum+i;
            }
        }
        System.out.println("sum is "+" "+sum);


    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter  termination number = ");
        int n=sc.nextInt();
        sc.close();
        printSum(n);
        sc.close();
    }
    
}
