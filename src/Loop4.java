import java.util.*;
public class Loop4 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("ENTER VALUE OF N = ");
        int n=sc.nextInt();
        sc.close();
        int sum=0;
        int i;
        for(i=1;i<=n;i++){
            System.out.print(i+" ");
            sum+=i;
        }
        System.out.println("");
        System.out.println("sum  = "+sum);
        sc.close();
    }
   
}
