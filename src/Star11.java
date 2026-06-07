import java.util.*;
public class Star11 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter n = ");
        int n=sc.nextInt();
        sc.close();
        System.out.println("");
        int i,j;
        int spaces;
        for(i=1;i<=n;i++){
            for(j=1;j<=i;j++){
                System.out.print("*");

            }
            spaces=2*(n-i);
            for(j=1;j<=spaces;j++){
                System.out.print(" ");

            }
            for(j=1;j<=i;j++){
                System.out.print("*");

            }
            System.out.println();
        }
        for(i=n;i>=1;i--){
            for(j=1;j<=i;j++){
                System.out.print("*");

            }
            spaces=2*(n-i);
            for(j=1;j<=spaces;j++){
                System.out.print(" ");

            }
            for(j=1;j<=i;j++){
                System.out.print("*");

            }
            System.out.println();
        }
        sc.close();
    }
    
}
