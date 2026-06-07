import java.util.*;
public class Star13 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("ENter n");
        int n=sc.nextInt();
        sc.close();
        int i,j;
        for(i=1;i<=n;i++){
            for(j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            for(j=1;j<=5;j++){
                if(i==1||j==1||j==n||i==n){
                System.out.print("*"+" ");
            }
            else{
                System.out.print(" ");
            }
            }
            System.out.println("");
        }
        sc.close();
    }
    
}
