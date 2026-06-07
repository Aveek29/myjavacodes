import java.util.*;
public class Araay2dd{
    public static void main(String[] args) {
      try(Scanner sc=new Scanner(System.in)){
        System.out.println(" ENTER ROWS = ");
        int r=sc.nextInt();
        System.out.println("ENTER COLUMN = ");
        int c=sc.nextInt();
        int s=0;
        int ar[][]=new int[r][c];
        int i,j;
        System.out.println("enter "+r*c+" ELEMENTS IN ARRAY ");
        for(i=0;i<r;i++){
            for(j=0;j<c;j++){
                System.out.println("ENTER ("+i +","+j+")"+" ELEMENT OF ARRAY = ");
                ar[i][j]=sc.nextInt();

            }

        }
        System.out.println("ENTER ELEMENT TO BE SEARCHED = ");
        int x=sc.nextInt();
        for(i=0;i<r;i++){
            for(j=0;j<c;j++){
                if(ar[i][j]==x){
                    System.out.println("ELEMENT FOUND AT SLICES ("+i +","+j+")");
                     s=s+1;
                }
                

            }


        }
        if(s==0){
            System.out.println("ELEMENT NOT FOUND");
        }
     }

    }
 }
