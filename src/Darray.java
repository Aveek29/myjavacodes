import java.util.*;
public class Darray {
    public static  void removeDuplicatesFromArray(int ar[],int n){
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<n;i++){
            set.add(ar[i]);
        }
        
        Integer ar1[]=set.toArray(Integer[]::new); 
        for(int i:ar1){
            System.out.print(i +" ");
        }

        

    }
    public static void main(String[] args) {
        int ar[]={1,2,11,1,1,1,2,3,4,5,6,7,8,9,0,1,2,3,1,2,3,4,5,6,7,8,9};
        int n=ar.length;
        System.out.println("ARRAY AFTER DELETING DUPLICATES ->  ");
        removeDuplicatesFromArray(ar,n);

        
    }
    
}
