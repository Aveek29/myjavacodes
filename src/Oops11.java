

interface Animal{
    public void walk();
    
}
interface Herivibore{
    
    

}
class Horse implements Animal,Herivibore{
    @Override
    
    public void walk(){
        System.out.println("walks on legs");
        
    }

}
public class Oops11 {
    public static void main(String[] args) {
        Horse h1=new Horse();
        h1.walk();
    }
    
}
