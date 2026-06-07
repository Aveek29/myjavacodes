import java.util.*;

public class Mergesort {
    
    public static void joinConquerArray(int ar[],int mididx,int startidx,int lastidx){
        int mergedArray[]=new int[(lastidx-startidx)+1];
        int idx1=startidx;
        int idx2=mididx+1;
        int x=0;
        
        
        
        
        while(idx1<=mididx&&idx2<=lastidx){ 
            if(ar[idx1]<=ar[idx2]){
                mergedArray[x++]=ar[idx1++];
            }
            else{
                mergedArray[x++]=ar[idx2++];
            }
            

        }
        
        while(idx1<=mididx){
            mergedArray[x++]=ar[idx1++];

        }
        
        while(idx2<=lastidx){
            mergedArray[x++]=ar[idx2++];
            
        }
        
        for(int i=0 ,j=startidx;i<mergedArray.length;i++,j++){
            ar[j]=mergedArray[i];
            
            

        }
        
        
           
        


    }

    public static void mergeDivideAraay(int ar[],int startidx,int lastidx){
        if(startidx>=lastidx){
            return;
        }
        
        
        int mididx=startidx+(lastidx-startidx)/2;
        
        mergeDivideAraay(ar, startidx,mididx);
        
        mergeDivideAraay(ar, mididx+1, lastidx);
        
        joinConquerArray(ar,mididx,startidx,lastidx);
    }
    public static void main(String[] args) {
        try(Scanner sc=new Scanner(System.in)){
            System.out.print("ENTER SIZE OF ARRAY TO SORT--> ");
            int n=sc.nextInt();
            int ar[]=new int[n];
            System.out.println("ENTER ELEMENTS IN ARRAY...... ");
            for(int i=0;i<n;i++){
                int m=i+1;
                System.out.print("ENTER "+m+" ELEMENT OF ARRAY->> ");
                ar[i]=sc.nextInt();
                
            }  
            System.out.println("ARRAY BEFORE MERGE SORT..... ");
            for(int j=0;j<n;j++){
                int m=j+1;
                System.out.println(m+" Element of ARRAY =  "+ar[j]);

            }
            int startidx=0;
            int lastidx=n-1;
            mergeDivideAraay(ar,startidx,lastidx);
            System.out.println("ARRAY AFTER SORTING ----> ");
            for(int j=0;j<n;j++){
                 int m=j+1;
                 System.out.println(m+" Element of ARRAY = "+ar[j]);

            }
            


        }
    }
    
}
