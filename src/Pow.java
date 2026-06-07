import java.util.*;
public class Pow {
    public static int calculatePow(int b,int e){
        if(e==0){
            return 1;
        }
        return(b*(calculatePow(b, e-1)));

    }
    public static void main(String[] args) {
        try(Scanner sc=new Scanner(System.in)){
            int b,e;
            System.out.println("ENTER BASE-> ");
            b=sc.nextInt();
            System.out.println("ENTER EXPONENT-> ");
            e=sc.nextInt();
            System.out.println(b +" RAISE TO POWER "+e );
            int res= calculatePow(b,Math.abs(e));
            System.out.println("RESULT -> "+res);

        
        }
    }
    
}
