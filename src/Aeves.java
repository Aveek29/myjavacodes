import java.util.*;
public class Aeves{
    public static void checkEves(int n){
        if(n%2==0){
            System.out.println("EVEN ");

        }
        else{
            System.out.println("ODD");
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number to check = ");
        int n=sc.nextInt();
        sc.close();
        checkEves(n);
        sc.close();

    }
}    

