
import java.util.*;
public class Avg {
    public static void checkAvg(int a,int b,int c){
        double avg=(double)(a+b+c)/3;
        System.out.println("AVERAGE IS "+avg);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a = ");
        int a=sc.nextInt();
        System.out.println("enter b = ");
        int b=sc.nextInt();
        System.out.println("enter c = ");
        int c=sc.nextInt();
        sc.close();
        checkAvg(a,b,c);
        sc.close();

    }
    
}
