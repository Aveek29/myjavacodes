
import java.util.*;
public class Star3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter NUMber ");
        int n=sc.nextInt();
        sc.close();
        System.out.println("");
        int i;
        int j;
        for(i=0;i<n;i++){
            for(j=0;j<i+1;j++){
                System.out.print("*");
                System.out.print(" ");

            }
            System.out.println("");

        }
        sc.close();
    }  
}
