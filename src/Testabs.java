
interface A{
    void run();
}
abstract class X implements  A{
    @Override
    public void run(){
        System.out.println("hello");
    }
}
class S extends X{

}
public class Testabs{
    public static void main(String[] args) {
        S s=new S();
        s.run();
        
    }
}




