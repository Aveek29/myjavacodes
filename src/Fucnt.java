interface I1{
    static void defaul(){
        System.out.println("HELLO");
    }

}

@FunctionalInterface
interface I2 extends I1{
    void show();

}

public class Fucnt {
    public static void main(String[] args) {
        I2 a=()->System.out.println("HELLO BRO");
        a.show();

        

        
    }
    
}
