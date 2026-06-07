import java.util.*;
public class Recursion19 {
    public static int countTotalWays(int n,int m){
        if(n==m){
            return 2;
        }
        else if(n<m){
            return 1;
            
        }
        
        int horizontalPlacment=countTotalWays(n-1, m);
        
        int verticalPlacment=countTotalWays(n-m, m);
        
        return(horizontalPlacment+verticalPlacment);
    }
    public static void main(String[] args) {
        try(Scanner sc=new Scanner(System.in)){
            System.out.println("ENTER HORIZONTAL BOUNDARY(ROW IN MATRIX VIEW) = ");
            int n=sc.nextInt();
            System.out.println("ENTER VERTICAL BOUNDARY(COLUMN IN MATRIX VIEW) = ");
            int m=sc.nextInt();
            int totalways=countTotalWays(n,m);
            System.out.println("TOTAL NUMBER OF WAYS FOR PLACEMENT OF TILE =  "+totalways);

        }
        
    }
    
}
