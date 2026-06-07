
import java.util.ArrayList;
import java.util.Collections;


public class AraayList1 {
    public static void main(String[] args) {
        
        
        
       
        ArrayList<Integer> list_int1=new ArrayList<>(); 
    
    
    
    




       
       
       list_int1.add(1);
       list_int1.add(3);
       list_int1.add(4);
       
       System.out.println(list_int1);


        
        
        int ele=list_int1.get(0);
        System.out.println(ele);
        System.out.println(list_int1.get(1));

        
        
        
        list_int1.add(2,6);
        System.out.println(list_int1);
        


        
        
        list_int1.set(1,7);
        System.out.println(list_int1);
           


        
        
        list_int1.remove(1); 
        System.out.println(list_int1);



        
        
        System.out.println(list_int1.size());
        int size=list_int1.size();
        System.out.println(size);


        
       
       
        for(int i=0;i<list_int1.size();i++){
            System.out.print(list_int1.get(i)+" ");
        }
        System.out.println();
           




        
        
        
        Collections.sort(list_int1);
        System.out.println(list_int1);
   
   
   
    }

    
    
}
