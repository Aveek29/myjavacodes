interface F1{ 


    void show();
    void display();




}
abstract  class X implements F1{
   
    @Override
    
    public void show(){
        System.out.println("in x class");
    }
   
}
class Y extends X{
    @Override
    public void display(){
        System.out.println("in Y");
    }


}
public class Intre {
    public static void main(String[] args) {
        Y x=new Y();
        x.show();
        x.display();
        
    }
    
}
