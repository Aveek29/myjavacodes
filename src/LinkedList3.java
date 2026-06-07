
import java.util.LinkedList;
public class LinkedList3 {
    public static void main(String[] args) {
        LinkedList<String> list=new LinkedList<>();
        LinkedList<String> list2=new LinkedList<>();
        
        list.addFirst("BARCELONA");
        list.addFirst("SEVILLA");
        list.addFirst("MANCHESTOR");
        list.addFirst("LISBON");
        list.addFirst("SPAIN");
        list.addFirst("EGYPT");
        list.addFirst("ROME");
        list.addFirst("ROMANIA");
        System.out.println(list);
        list.addFirst("HUNGARY");
        System.out.println(list);
        
        list.add("CROATIA");
        System.out.println(list);
        list.add("NETHERLANDS");
        System.out.println(list);
        list.addFirst("ROSARIO");
        System.out.println(list);
        list.addFirst("ENGLAND");
        System.out.println(list);
        
        list.add("MADRID");
        System.out.println(list);
        list.add("DUTCH");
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
        
        for(int i=list.size()-1;i>=0;i--){
            list2.add(list.get(i));
        }
        for(int i=0;i<list2.size();i++){
            System.out.print(list2.get(i)+" -> ");
        }
        System.out.print("NULL");
        System.out.println();
 
        System.out.println("   XXX  ");
        System.out.println(list);
        System.out.println(   "  XXX  ");
        System.out.println(list2);
        

        



    }

    
}
