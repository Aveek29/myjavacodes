import java.util.*;
public class ITERATOR2 {
    public static void main(String[] args) {
        List<Integer> lst=new LinkedList<>();
        lst.add(6);
        lst.add(30);
        
       Iterator<Integer> it=lst.iterator();
        
        System.out.println(lst);
        it.next();
        it.remove();
        System.out.println(lst);
      
    }
    
}
