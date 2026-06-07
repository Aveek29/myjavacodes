import java.util.*;
public class Great {
    public static int checkGreat(int a ,int b){
        int max=0;
        if(a!=b){
            if(a>b){
                max=a;
            }
            else{
                max=b;
            }

        }
        return max;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a= ");
        int a=sc.nextInt();
        System.out.println("enter b= ");
        int b=sc.nextInt();
        sc.close();
        int max=checkGreat(a,b);
        System.out.println("maximum is = "+"  "+max);
        sc.close();
    }
    
}
