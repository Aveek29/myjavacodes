
import java.util.Scanner;

public class Prime { 
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter number to check prime");
        int n=sc.nextInt();
        sc.close();
        int coun=0; 
        int i;
        for(i=1;i<=n;i++){
            if(n%i==0){
                coun++;


            }

        }
        if(coun==2){
            System.out.println("PRIME");
            
        }
        else{
            System.out.println("NOT PRIME");
        }
        sc.close();
    }

} 

    

