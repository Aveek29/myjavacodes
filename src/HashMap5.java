import java.util.*;
public class HashMap5 {
    public static void findInterSection(int ar1[],int ar2[],int n1,int n2){
        HashSet<Integer> set=new HashSet<>();
        int count=0;
        for(int i=0;i<n1;i++){
            set.add(ar1[i]);
        }
        for(int i=0;i<n2;i++){
            if(set.contains(ar2[i])){
                System.out.print(ar2[i] +" ");
                count++;
                set.remove(ar2[i]);

            }
        
        }
        System.out.println("");
        System.out.println("NUMBER OF ELEMENTS IN INTERSECTION OF TWO ARRAYS ->  "+count);
        
    }
    public static void main(String[] args) {
        int ar1[]={1,2,3,2,3,4,5,6,7,5,4,245,35,9,4,2};
        int ar2[]={2,4,5,6,74,26,23,45,6,7,6,3,2};
        int n1=ar1.length;
        int n2=ar2.length;
        System.out.println("NOW INTERSECTION OF THE ARRAYS  -> ");
        findInterSection(ar1,ar2,n1,n2);
        
    }
    
}
