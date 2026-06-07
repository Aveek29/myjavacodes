import java.util.*;
public class Star9{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter NUmber");
        int n=sc.nextInt();
        sc.close();
        int i,j;
        int num=1;
        for(i=1;i<=n;i++){
            for(j=1;j<=i;j++){
                System.out.print(num);
                num++;
                System.out.print(" ");

            }
            System.out.println("");
        }
        sc.close();
    }
}
