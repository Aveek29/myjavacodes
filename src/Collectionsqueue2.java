import java.util.*;
public class Collectionsqueue2{
    public static void main(String[] args) {
        
        Queue<Integer>  q1=new ArrayDeque<>();
        q1.add(1);
        q1.add(2);
        q1.add(3);
        q1.add(4);
        q1.add(5);
        q1.add(6);
        q1.add(7);
        q1.add(8);
        q1.add(9);
       
        while(!q1.isEmpty()){
            System.out.println(q1.peek());
             q1.remove();
        }
        System.out.println(q1.peek());
        
    }

    

}

