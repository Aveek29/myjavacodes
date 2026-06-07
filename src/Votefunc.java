import java.util.*;
public class Votefunc {
    public static int checkAge(int age){
       int  max;
        if(age>=18){
            max=1;
        }
        else{
            max=-1;
        }
        return max;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter your age = ");
        int age=sc.nextInt();
        sc.close();
        int max;
        max=checkAge( age);
        if(max==1){
            System.out.println("eligible");
           
            
        }
        else{
            System.out.println("not eligible");
        }
        sc.close();
    }
    
}
