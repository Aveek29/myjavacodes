interface In1{
    
    void m1();
    void m2();


}
interface In2{
    void m3();
    void m4();
}
abstract class B implements In1,In2{
    
    @SuppressWarnings("override")
    public  void m1(){
        System.out.println("HELLO 1");
    }
   
    @SuppressWarnings("override")
    public  void m2(){
        System.out.println("HELLO 2");
    }
    @SuppressWarnings("override")
    public  void m3(){
        System.out.println("HELLO 3");
    } 
    @SuppressWarnings("override")
    public  void m4(){
        System.out.println("HELLO 4");
    }

}
class X extends B{
    
    

}

public class Intern2{



    

    public static void main(String args[]){
        X a=new X();
        a.m1();
        a.m2();
        a.m3();
        a.m4();
        
    }
}