
import java.util.HashSet;
import java.util.Iterator;
public class Hashset111 {
    public static void main(String[] args) {
        HashSet<Integer> set=new HashSet<>();
        
        set.add(1);   
        set.add(2);   
        set.add(3);   
        set.add(4);   
        set.add(5);   
        set.add(6);   
        set.add(7);   
        set.add(8);   
        set.add(9);   
        set.add(10); 
        set.add(1); 
        
        System.out.println("SIZE OF SET = "+set.size()); 
        
        if(set.contains(1)){
            System.out.println("SET CONTAINS 1 ");
        }
        if(!(set.contains(14))){
            System.out.println("SET DOES NOT CONTAINS 14");
        }
        
        set.remove(1);
        System.out.println("DELETED 1 FROM SET");
        if(!(set.contains(1))){
            System.out.println("SET DOES NOT CONTAINS 1 ");
        }
        
      
      
      Iterator<Integer> it=set.iterator();
      while(it.hasNext()){
        System.out.print(it.next()+" ");
      }
      System.out.println();
      
      System.out.print(set);

             
    }
    
}

