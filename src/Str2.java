import java.util.*;
public class Str2 {
    public static void main(String[] args) {
        try(Scanner sc=new Scanner(System.in)){
            System.out.println("ENTER SIZE OF STRING ARRAY = ");
            int n=sc.nextInt();
            String ar[]=new String[n];
            int len=0;
            for(int i=0;i<n;i++){
                int K=i+1;
                System.out.println("ENTER "+K+ " STRING OF ARRAY");
                ar[i]=sc.next();
                len=len+ar[i].length();
               
            }
        
            System.out.println("TOTAL LENGTH =  "  +len);


        }
    }
    
}
