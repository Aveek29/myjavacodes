class ABC{
     int counter =0;
     public synchronized void increment(){
        counter ++;
    }
}
public class Synchrozied1 {
   public static void main(String[] args) {
    ABC c=new ABC();
    Thread t1=new Thread(){
        @Override
        public  void run(){
            for(int i=0;i<=1000;i++){
                c.increment();

            }
        }
    };
      Thread t2=new Thread(){
        @Override
        public  void run(){
            for(int i=0;i<=1000;i++){
                c.increment();

            }
        }
    };
    t1.start();
    t2.start();
   try{ 
    
    t1.join();
    t2.join();
  }
  catch(InterruptedException e){
    System.out.println(e);
  }


    System.out.println(c.counter);
       
   }
}
    