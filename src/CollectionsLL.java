
import java.util.LinkedList;
public class CollectionsLL {
    public static void main(String[] args) {
        LinkedList<String> list=new LinkedList<>();
        
        list.addFirst("AVEEK");
        System.out.println(list);
        list.addFirst("PATEL");
        System.out.println(list);
        
        list.add("AVEEK");
        System.out.println(list);
        list.add("PATEL");
        System.out.println(list);
        list.addFirst("AVEEK");
        System.out.println(list);
        list.addFirst("PATEL");
        System.out.println(list);
        
        list.add("AVEEK");
        System.out.println(list);
        list.add("PATEL");
        System.out.println(list);
        
        System.out.println("SIZE OF LINKED LIST-> "+list.size());
        
        list.removeFirst();
        System.out.println(list);
        list.removeFirst();
        System.out.println(list);
        
        list.removeLast();
        System.out.println(list);
        list.removeLast();
        System.out.println(list);
        for(int i=0;i<list.size();i++){
            System.out.print(list.get(i)+" -> ");
        }
        System.out.println("NULL");

        
        

        



    }

    
}
