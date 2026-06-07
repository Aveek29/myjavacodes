import java.util.*;
public class Table {
    @SuppressWarnings("ConvertToTryWithResources")
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter number");
        int n=sc.nextInt();
        sc.close();
        int i;
        System.out.println("it is given as");
        for(i=1;i<11;i++){
           
            System.out.println(" ");
            System.out.println(i*n);
        }
          sc.close();


    }
    
}
