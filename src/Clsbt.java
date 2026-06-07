import java.util.*;
public class Clsbt {
    public static void main(String[] args) {
        try(Scanner sc= new Scanner(System.in)){
            System.out.println("enter n = ");
            int n=sc.nextInt();
            System.out.println("enter index to set bit to 0 = ");
            int i=sc.nextInt();
            int bm=1<<i;
            System.out.println("operation succesfull");
            System.out.println("NOW NUMBER BECOMES = " +((~bm)&n) );
        }
    }
    
}




