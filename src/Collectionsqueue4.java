import java.util.*;
public class Collectionsqueue4 {
    static class Queue11{
        static Stack<Integer> s1=new Stack<>();
        static Stack<Integer> s2=new Stack<>();
        public  boolean isEmpty(){
            return(s1.isEmpty() && s2.isEmpty());
        }
        public void add(int data){
            while(!s1.isEmpty()){
                s2.push(s1.pop());
                
            }
            s1.push(data);
            
            while(!s2.isEmpty()){
                s1.push(s2.pop());
            }
        

            }
            public int remove(){
                if(isEmpty()){
                    System.out.println("EMPTY QUEUE->>>");
                    return -1;
                }
                return(s1.pop());
            }
            public int peek(){
                if(isEmpty())
                {
                    System.out.println("EMPTY QUEUE->>> ");
                    return -1;
                }
                return(s1.peek());
            }
        }
        public static void main(String[] args) {
            Queue11 q1=new Queue11(); 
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
    

