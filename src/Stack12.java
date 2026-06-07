import java.util.ArrayList;

public class Stack12 {
    static class Stack {
        @SuppressWarnings("FieldMayBeFinal")
        private ArrayList<Integer> list = new ArrayList<>(); 

        
        public boolean isEmpty() {
            return list.isEmpty();
        }

        
        public void push(int data) {
            list.add(data); 
        }

        
        public int pop() {
            if (isEmpty()) {
                System.out.println("STACK UNDERFLOW");
                return -1;
            }
            int top = list.get(list.size() - 1); 
            list.remove(list.size() - 1);       
            return top;
        }

        
        public int peek() {
            if (isEmpty()) {
                System.out.println("STACK UNDERFLOW");
                return -1;
            }
            return list.get(list.size() - 1); 
        }
    }

    public static void main(String[] args) {
        Stack s1 = new Stack(); 

        
        for (int i = 1; i <= 12; i++) {
            s1.push(i);
        }

        
        System.out.println("Stack elements (top to bottom):");
        while (!s1.isEmpty()) {
            System.out.println(s1.peek()); 
            s1.pop();                      
        }

        
        System.out.println("The stack is now empty.");
    }
}
