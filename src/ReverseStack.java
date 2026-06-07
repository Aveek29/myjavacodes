import java.util.*;
public class ReverseStack  {
    
    public static void insertBottom(int data,Stack<Integer> s1){
            if(s1.isEmpty()){
                s1.push(data);
                return;
            }
            int top=s1.pop();
            insertBottom(data, s1);
            s1.push(top);
        }
        public static void reverseStack(Stack<Integer> s1){
            if(s1.isEmpty()){
               return;
            }
            
            int top=s1.pop();
            reverseStack(s1);
            insertBottom(top, s1);
    
            
        }
        public static void main(String[] args) {
            Stack<Integer> s1=new Stack<>();
            s1.push(1);
            s1.push(2);
            s1.push(3);
            s1.push(4);
            reverseStack(s1);
            while(!s1.isEmpty()){
            System.out.println(s1.peek()+" ");
            s1.pop();
        }
    
    
    }
    
}
