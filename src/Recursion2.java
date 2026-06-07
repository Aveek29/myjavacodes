import java.util.*;
public class Recursion2 {
    public static void printNumb(int n,int x) {
        if(n==(x+1)){
            return;
        }
        System.out.print(n    +" ");
        printNumb(n+1,x);
        
        
    }
    public static void main(String[] args) {
        try(Scanner sc=new Scanner(System.in)){
            System.out.println("ENTER NUMBER = ");
            int x=sc.nextInt();
            int n=1;
            printNumb(n,x);


        }
    }
}   