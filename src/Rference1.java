
import java.util.function.Supplier;



class Reference1{
    public void show(){
        System.out.println("HELLO BRO");
    }
    static void display(){
        System.out.println("hello hu hi hello");
    }
    public Reference1(){
        System.out.println("hello");
    }
}
public class Rference1 {
    public static void main(String[] args) {
        
        Reference1 r1=new Reference1();
        Runnable ref =  r1 ::show;
        ref.run();




        
        Runnable rf=Reference1::display;
        rf.run();
        

        
        Supplier<Reference1> rcn = Reference1::new;
        rcn.get(); 
        
    }
    
}
