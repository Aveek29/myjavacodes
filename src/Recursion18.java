
import java.util.*;
public class Recursion18 {
    public static int countTotalPath(int i,int j,int n,int m){
        if(i==n||j==m){
            return 0;
        }
        if((i==n-1) && (j==m-1)){
            return 1;
        }
        
        int downward=countTotalPath(i+1, j, n, m);
        
        int rightward=countTotalPath(i, j+1, n, m);
        return(downward+rightward);

    }
    public static void main(String[] args) {
        try(Scanner sc=new Scanner(System.in)){
            System.out.println("ENTER NUMBER OF ROWS = ");
            int n=sc.nextInt();
            System.out.println("ENTER NUMBER OF COLUMNS = ");
            int m=sc.nextInt();
            int i=0;
            int j=0;
            int totalPath=countTotalPath(i,j,n,m);
            System.out.println("TOTAL NUMBER OF PATH =  "+totalPath);

        }
    }
    
}
