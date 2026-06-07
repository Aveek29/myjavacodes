import java.util.*;
public class Star7{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter NUmber");
        int n=sc.nextInt();
        sc.close();
        int i,j;
        for(i=1;i<=n;i++){
            for(j=n;j>=i;j--){
                System.out.print(j);
                System.out.print(" ");

            }
            System.out.println("");
        }
        sc.close();
    }
}
