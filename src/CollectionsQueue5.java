import java.util.*;
public class CollectionsQueue5 { 
    static class Queue12{
        static Stack<Integer> s1=new Stack<>();
        static Stack<Integer> s2=new Stack<>();
        public  boolean isEmpty(){
            return(s1.isEmpty() && s2.isEmpty());
        }
        public void add(int data){
            s1.push(data);
          
        
        }
        public int remove(){
            if(isEmpty()){
            
                return -1;
            }
            while(!s1.isEmpty()){
                s2.push(s1.pop());
            }
            int result =s2.pop();
            while(!s2.isEmpty()){
                s1.push(s2.pop());
            }
          
            return result;
        }
        public int peek(){
            if(isEmpty()){
                System.out.println("EMPTY QUEUE->> ");
                return -1;
            }
            while(!s1.isEmpty()){
                s2.push(s1.pop());
            }
            int result =s2.peek();
            while(!s2.isEmpty()){
                s1.push(s2.pop());
            }
         
            return result;
        }

    }
    public static void main(String[] args) {
        Queue12 q1=new Queue12(); 
        q1.add(1);
        q1.add(2);
        q1.add(3);
        q1.add(4);
        q1.add(5);
        q1.add(6);
        q1.add(7);
        q1.add(8);
        q1.add(9);
        q1.add(10);
       
        while(!q1.isEmpty()){
            System.out.print(q1.peek()+" ");
             q1.remove();
        }
        System.out.println("");
        System.out.println("QUEUE IS EMPTY NOW  ->> ");
        q1.add(1);
       
        q1.add(2);
        while(!q1.isEmpty()){
            System.out.print(q1.peek()+" ");
             q1.remove();
        }
        
    }
    
}

