import java.util.*;
public class Sum2 {
    public static int  sumAdd(int a,int b){
        int sum=a+b;
        return sum;
        
        

    }

    
    public static void main(String[] args) {
     Scanner sc=new Scanner(System.in);
     System.out.println("ENter a");
     int a=sc.nextInt();
     System.out.println("enter b");
     int b=sc.nextInt();
     sc.close();
     int sum =sumAdd(a,b);
     System.out.println(sum);
     sc.close();
            
    }
    
}
