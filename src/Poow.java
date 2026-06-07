import java.util.*;
public class Poow {
    public static double givePow(int x,int y){
        return Math.pow(x,y);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter  value of x =");
        int x=sc.nextInt();
        System.out.println("enter value of y");
        int y=sc.nextInt();
        sc.close();
        double result=givePow(x,y);
        System.out.println(result);
        sc.close();
    }
    
}
