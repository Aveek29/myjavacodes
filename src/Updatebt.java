import java.util.*;
public class Updatebt{
    public static void main(String[] args) {
        try(Scanner sc= new Scanner(System.in)){
            System.out.println("enter n = ");
            int n=sc.nextInt();
            System.out.println("enter index to UPDATE BIT TO 0 OR 1 = ");
            int i=sc.nextInt();
            int bm=1<<i;
            System.out.println("ENTER WHAT TO PERFORM O OR 1 ");
            int ch=sc.nextInt();
            System.out.println("operation succesfull");
            if(ch==1){
            System.out.println("NOW NUMBER BECOMES = "+(bm|n));
            }
            else{
                System.out.println("NOW NUMBER BECOMES = " +((~bm)&n) );
            }
        }
    }
    
}
