import java.util.*;
public class Untitled2 {
    public static void main(String[] args) {
        try(Scanner sc=new Scanner(System.in)){
            System.out.println("ENTER NUMBER TO FIND ARM -> ");
            int n=sc.nextInt();
            int arm=0;
            int dcount=0;
            int rem;
            int temp=n;
            while(n!=0){
                n=n/10;
                dcount++;
            }
            n=temp; 
            while(n!=0){
                rem=n%10;
                arm = arm + (int)Math.pow(rem,dcount);
                n=n/10;
                
            }
            if(temp==arm){
                System.out.println("ARM");
            }
            else{
                System.out.println("NOT ARM");
            }

            
        }
    }
    
}
