import java.util.*;
public class Array2 {
    public static void main(String[] args) {
        try(Scanner sc=new Scanner(System.in)){
            System.out.println("Enter Size of Array = ");
            int size=sc.nextInt();
            int marks[]=new int[size];
            int i,j;
            for(i=0;i<size;i++){
                int k=i+1;
                System.out.println("ENTER MARKS of "+k +" SUBJECT   = ");
                marks[i]=sc.nextInt();
            }
            for(j=0;j<size;j++){
                System.out.println("MARKS = "+marks[j]);


            }
        }

    }
    
}
