public class Queue2 {
    
    
    static class CircQueue{
    private   int ar[];
    private   int rear=-1;
    private   int front=-1;
    private   int size;

        public  CircQueue(int n) {
            ar= new int[n];
            this.size=n;
        }

        public CircQueue() {
        }
        public  boolean isEmpty(){
            return(rear==-1 && front==-1);
        }
        public  boolean isFull(){
            return((rear+1)%size==front);
        }
        
        public  void add(int data){
            if(isFull()){
                System.out.println("OVERFLOW->");
                return;
            }
            else if(isEmpty()){
                front=0;
            }
            rear=(rear+1)%size;
            ar[rear]=data;
        }
        
        public  int remove(){
            if(isEmpty()){
                System.out.println("UNDERFLOW->");
                return -1;
            }
            int result=ar[front];
          
            if(front==rear){
                
                rear=front=-1;

            }
            else{
            front=(front+1)%size;
            }
            return result;
        }
        
        public int peek(){
            if(isEmpty()){
                System.out.println("UNDERFLOW->");
                return -1;
            }
            int peekele=ar[front];
            return peekele;
        }
        public void printQueue(){
            if(isEmpty()){
                System.out.println("UNDERFLOW");
            }
            int i=front;
            while(true){
                if(isEmpty()){
                    System.out.println("EMPTY QUEUE->> ");
                    return;
                }
                System.out.print(ar[i]+" ");
                if(i==rear){
                    break;
                }
                i=(i+1)%size;
                

            }
            
            System.out.println(" ");
           
            
            
        }
    

    }
    public static void main(String[] args) {
        
        CircQueue q1 = new CircQueue(5);
        q1.add(1);
        q1.add(2);
        q1.add(3);
        q1.add(4);
        q1.remove();
        q1.remove();
        q1.add(5);
        q1.printQueue();
        q1.add(6);
        q1.printQueue();
        System.out.println(q1.peek());
    
        

       
        
    }
    
}
