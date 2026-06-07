import java.util.*;
public class Foreach {
    public static void main(String[] args) {
        LinkedList<Integer> ll=new LinkedList<>();
        ll.add(3);
        ll.add(50);
        ll.add(12);
        ll.forEach( item->System.out.println(item));

    }
    
}
