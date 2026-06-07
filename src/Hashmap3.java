import java.util.*;
public class Hashmap3 {
    public static void main(String[] args) {
        int ar[]={1,2,1,1,1,1,1,2,2,2,2,2,2,2}; 
        int n=ar.length;
        
        
        HashMap<Integer,Integer> map=new HashMap<>();
        
        for(int i=0;i<n;i++){
            if(map.containsKey(ar[i])){
                map.put(ar[i] ,  map.get(ar[i]) + 1); 

            }
            else{
                map.put(ar[i],1);
            }
        }
        
        int req=n/3;
        for(int key:map.keySet()){
            if(map.get(key) > req){
                System.out.print(key +" ");
            }
        }

        
        
        
    }
    
}
