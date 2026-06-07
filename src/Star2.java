import java.util.*;
public class Star2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter rows");
        int n=sc.nextInt();
        System.out.println("enter cloumns");
        int m=sc.nextInt();
        sc.close();
        int i,j;
        for(i=1;i<=n;i++){
            for(j=1;j<=m;j++){
                if(i==1||j==1||i==n||j==m){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
          
            }
            System.out.println();
        
        }
        sc.close();

        
    }

    
}
