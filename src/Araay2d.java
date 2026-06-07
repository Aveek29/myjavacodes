import java.util.*;
public class Araay2d {
    public static void main(String[] args) {
       try(Scanner sc=new Scanner(System.in)){
        System.out.println("ENTER NUMBER OF ROWS = ");
        int r=sc.nextInt();
        System.out.println("ENTER NUMBER OF COLUMNS = ");
        int c=sc.nextInt();
        int ar[][]=new int[r][c];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
            System.out.println("ENTER  "+(i+1)+(j+1) +" ELEMENT OF ARRAY = ");
            ar[i][j]=sc.nextInt();
            }
        }
        System.out.println("ARRAY IS    ");
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++)
            System.out.println(" ELEMENT OF ARRAY =  " +ar[i][j]);
            
        
        

            
        }
       
    
     }
  }


}
   
   

