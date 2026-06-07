import java.util.*;
public class Insertsrt{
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
            for(int i=1;i<n;i++){
                int j=i-1;
                int current=ar[i];
                while((j>=0)&&(current<ar[j])){
                
                
                   ar[j+1]=ar[j];
                   j--; 
  
                }  
                   
                   
                   ar[j+1]=current;

            }

            
            
                
    
                
             System.out.println("ARRAY AFTER SORTING ");
                
                
                
            for(int k=0;k<n;k++){
                    int l=k+1;
                    System.out.println( +l+" ELEMENT OF ARRAY = "+ar[k]);
                }    
                    
            
            }


        }
    } 
     
    

