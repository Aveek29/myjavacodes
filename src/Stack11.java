public class Stack11{
    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            next=null;
        }
    }
    static class Stack{
        public static  Node head;
        public static boolean isEmpty(){
                    return(head==null);
                }
                public static void push(int data){
                    Node newNode=new Node(data);
                    if(isEmpty()){

                head=newNode;
                return;

            }
            newNode.next=head;
            head=newNode;
        

        }
        public static int pop(){
            if(isEmpty()){
                System.out.println("EMPTY STACK");
                return -1;
            }
            int info=head.data;
            head=head.next;
            return(info);

        }
        public static int peek(){
            if(isEmpty()){
                System.out.println("EMPTY STACK");
                return -1;
            }
            Node top=head;
            int info=top.data;
            return info;

        }
        
    }
    @SuppressWarnings("static-access")
    public static void main(String[] args) {
        Stack s1=new Stack();
        s1.push(1);
        s1.push(2);
        s1.push(3);
        s1.push(4);
        s1.push(5);
        s1.push(6);
        s1.push(7);
        s1.push(8);
        s1.push(9);
        s1.push(10);
        s1.push(11);
        s1.push(12);
        while(!s1.isEmpty()){
            System.out.println(s1.peek());
            s1.pop();


        }
    }
}
    
   