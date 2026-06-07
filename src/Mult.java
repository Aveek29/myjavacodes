import java.util.*;
public class Mult {
    public static int multAb(int a ,int b){
        int multiply=a*b;
        return multiply;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a= ");
        int a=sc.nextInt();
        System.out.println("enter b =");
        int b=sc.nextInt();
        sc.close();
        int multiply=multAb(a,b);
        System.out.println(multiply);
        sc.close();

    }

    
}

