import java.util.*;
public class Get {
    public static void main(String[] args) {
        try(Scanner sc=new Scanner(System.in)){
            System.out.println("ENTER N= ");
            int n=sc.nextInt();
            System.out.println("ENTER POSITION / INDEX OF BIT TO CHECK");
            int i=sc.nextInt();
            int bm=1<<i;
            if((bm&n)==0){
                System.out.println("BIT IS zero");
            }
            else{
                System.out.println("BIT IS 1");
            }
        }
    }
    
}
