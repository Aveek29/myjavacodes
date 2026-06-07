class Mythread2 extends Thread{
    @Override
    public void run(){
        System.out.println("THREAD IS CREATED.....");
    }
}
public class Mythread1 {
    public static void main(String[] args) {
        Mythread2 t1=new Mythread2();
        t1.start();
    
    }
    
}
