public class Queue3 {
    static  class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            next=null;
        }
     } 
        static  class LLabc{
            private Node head=null;
            private Node tail=null;
            public boolean isEmpty(){
                return(head==null && tail==null);
            }
            
            public void add(int data){
                Node newnode=new Node(data);
                if(isEmpty()){
                    head=tail=newnode;
                    return;
                }
                tail.next=newnode;
                tail=newnode;


            }
            public int remove(){
                if(isEmpty()){
                    System.out.println("EMPTY QUEUE->");
                    return -1;
                }
                int result=head.data;
                head=head.next;
                if(head==null){
                    tail=null;
                }
                return result;
            }
            public int peek(){
                if(isEmpty()){
                    System.out.println("EMPTY QUEUE->");
                    return -1;
                }
                return(head.data);
            }
        }
    
    public static void main(String[] args) {
       
         LLabc llQueue = new LLabc();  

        
        llQueue.add(1);
        llQueue.add(2);
        llQueue.add(3);
        llQueue.add(4);
        llQueue.add(5);
        System.out.print(llQueue.remove()+" ");
        System.out.print(llQueue.remove()+" ");
        System.out.print(llQueue.remove()+" ");
        System.out.print(llQueue.remove()+" ");
        System.out.print(llQueue.remove()+" ");
        System.out.println(" ");
        
        System.out.println(llQueue.peek()+"  ");
        System.out.print(llQueue.remove());
       
     
    }
    

}
