import java.util.*;
public class Bubble {
    public static void main(String[] args) {
        try(Scanner sc=new Scanner(System.in)){
        System.out.println("enter size of array = ");
        int n=sc.nextInt();
        int ar[]=new int[n];
        int i;
        int j,k;
        for (i=0;i<n;i++){
            int l=i+1;
            System.out.println("ENTER "+l+" ELEMENT OF ARRAY = ");
            ar[i]=sc.nextInt();
        }
        System.out.println( " ARRAY BEFORE SORTING ");
        for (i=0;i<n;i++){
            int l=i+1;
            System.out.println(l+"  ELEMENT OF ARRAY = "+ ar[i]);
            
            
            
            
        }
        for(i=0;i<n-1;i++){
            for(j=0;j<n-1-i;j++){
                if(ar[j]>ar[j+1]){
                    k=ar[j];
                    ar[j]=ar[j+1];
                    ar[j+1]=k;
                }

            }
        }
        System.out.println(" ARRAY AFTER SORTING ");
        for (i=0;i<n;i++){
            int l=i+1;
            System.out.println(l+"  ELEMENT OF ARRAY = "+ ar[i]);
            
            
        }  
            
     }
        

   }
   
}
            
        
    
        
            
        
    
    

