import java.util.*;
public class Specialstar {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter NUMber ");
        int n=sc.nextInt();
        sc.close();
        System.out.println("");
        int i;
        int j;
        int k;
        for(i=1;i<=n;i++){
            for(j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            for(k=1;k<=i;k++){
                System.out.print("*");
                System.out.print(" ");

            }
            System.out.println("");

        }
        
        
        sc.close();
    }  
}
