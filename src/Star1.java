import java.util.*;
public class Star1 {
    @SuppressWarnings("resource")
    public static void main(String[] args) {
                                                                
        
        Scanner sc= new Scanner(System.in);
        System.out.println("ENTER NUMBER FOR SOLID RECTANGULAR = ");
        int n=sc.nextInt();
        int i,j ;
        for(i=1;i<=n;i++){
            for(j=1;j<=n;j++){
                System.out.print("*" );
            }
            System.out.println("");
        }
    }

    
}


