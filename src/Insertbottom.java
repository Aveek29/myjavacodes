import java.util.*;
public class Insertbottom  {
    
    public static void insertBottom(int data,Stack<Integer> s1){
            if(s1.isEmpty()){
                s1.push(data);
                return;
            }
            int top=s1.pop();
            insertBottom(data, s1);
            s1.push(top);
        }
        public static void main(String[] args) {
            Stack<Integer> s1=new Stack<>();
            s1.push(1);
            s1.push(2);
            s1.push(3);
            s1.push(4);
            insertBottom(0,s1);
            while(!s1.isEmpty()){
            System.out.println(s1.peek()+" ");
            s1.pop();
        }
    
    
    }
    
}
