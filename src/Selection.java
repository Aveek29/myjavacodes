import java.util.*;
public class Selection {
    public static void main(String[] args) {
        try(Scanner sc=new Scanner(System.in)){
            System.out.println("ENTER SIZE OF ARRAY = ");
            int n=sc.nextInt();
            int ar[]=new int[n];
            for(int i=0;i<n;i++){
                int l=i+1;
                System.out.println("ENTER "+l+" ELEMENT OF ARRAY = ");
                ar[i]=sc.nextInt();

            }
            System.out.println("ARRAY BEFORE SORTING ");
            for(int i=0;i<n;i++){
                int l=i+1;
                System.out.println( +l+" ELEMENT OF ARRAY = "+ar[i]);
                

            }
            for(int i=0;i<n-1;i++){
                int min_idx=i;
                for(int j=i+1;j<n;j++){
                    if(ar[min_idx]>ar[j]){ 
                        min_idx=j;
                    }
                    

                }
                int temp=ar[min_idx];
                ar[min_idx]=ar[i];
                ar[i]=temp;
                
    
                }
                System.out.println("ARRAY AFTER SORTING ");
                for(int k=0;k<n;k++){
                    int l=k+1;
                    System.out.println( +l+" ELEMENT OF ARRAY = "+ar[k]);
                }    
                    
            
            }


        }
    }
    

