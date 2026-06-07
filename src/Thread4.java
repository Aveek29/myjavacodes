class MyR implements Runnable{
    @Override
    public void  run(){
    System.out.println("CREATED ONE THREAD ");
    for(int i=1;i<=10;i+=2){
        System.out.println(i);
    }
           
 
 
 
 
 
 
 }


}
public class Thread4{
    @SuppressWarnings("UseSpecificCatch")
    public static void main(String[] args) {
        MyR r=new MyR();
     try{ 
      Thread t1=new Thread(r);
      t1.start();
      t1.join();
      for(int i=0;i<=10;i+=2){
        System.out.println(i);
        
      }
    }
    catch(Exception e){
        System.out.println(e);
    }
   
}

}