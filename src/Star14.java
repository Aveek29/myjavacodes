import java.util.*;
public class Star14{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter NUmber");
        int n=sc.nextInt();
        sc.close();
        int i,j;
        for(i=1;i<=n;i++){
            for(j=1;j<n-i;j++){
                System.out.print(" ");
            }
            for(j=1;j<=i;j++){
                System.out.print(i);
                System.out.print(" ");

            }
            System.out.println("");
        }
        sc.close();
    }
}
