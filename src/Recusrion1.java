import java.util.*;
public class Recusrion1 {
    public static void printNumb(int n) {
        if(n==0){
            return ;
        }
        System.out.println(n);
        printNumb(n-1);
        
    }
    public static void main(String[] args) {
        try(Scanner sc=new Scanner(System.in)){
            System.out.println("ENTER NUMBER = ");
            int n=sc.nextInt();
            printNumb(n);


        }
    }
    
}
