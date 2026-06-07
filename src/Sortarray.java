import java.util.*;

public class Sortarray {
    public static void main(String args[]){

      int ar[]={3,1,3,5,6};
      Arrays.sort(ar);
      for(int item:ar){
        System.out.print(item+"-> ");
     }
     System.out.println("NULL");


      LinkedList<Integer> ll=new LinkedList<>();
      ll.add(4);
      ll.add(7);
      ll.add(3);
      Collections.sort(ll);
      System.out.println(ll);
       
    }
    
}
