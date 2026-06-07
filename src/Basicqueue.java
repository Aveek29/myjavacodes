public class Basicqueue {
    static class Queue{ 
        static int ar[];
        static int size;
        static int rear=-1;
        @SuppressWarnings("static-access")
        Queue(int n){
            ar=new int[n];
            this.size=n;

        }
        public static boolean isEmpty(){
            return(rear==-1);
        }
        public static void  add(int data){
            if(rear==size-1){
                System.out.println("OVERFLOW->");
                return ;
            }
            rear++;
            ar[rear]=data;

        }
        public static int remove(){
            if(isEmpty()){
                System.out.println("UNDERFLOW->");
                return-1;
            }
            int front=ar[0];
            for(int i=0;i<rear;i++){
              
                ar[i]=ar[i+1];
            }
            
            rear--;
            return front;
        }
        public static int peek(){
            if(isEmpty()){
                System.out.println("UNDERFLOW->");
                return-1;
            }
            
            int front=ar[0];
            return front;
        }

    }
    @SuppressWarnings("static-access")
    public static void main(String[] args) {
        
        Queue q1=new Queue(5);
        q1.add(1);
        q1.add(2);
        q1.add(3);
        q1.add(4);
        q1.add(5);
        while(!q1.isEmpty()){
            System.out.println(q1.peek());
            q1.remove();
        }
    }
    }
    

    

