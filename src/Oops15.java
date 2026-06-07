class Animal {
   

    public void printInfo(int id) { 
        System.out.println("Animal ID: " + id);
    }

    public void printInfo(float weight) { 
        System.out.println("Animal Weight: " + weight + " kg");
    }

    public void printInfo(boolean isWild) { 
        System.out.println("Is Wild Animal: " + isWild);
    }

    public void printInfo(String symbol) { 
        System.out.println("Animal Symbol: " + symbol);
    }

    
    Animal() {
        System.out.println("Hey!! You created an animal.");
    }
}

public class Oops15 {
    public static void main(String[] args) {
        Animal a1 = new Animal();

        
        a1.printInfo(101);         
        a1.printInfo(45.5f);       
        a1.printInfo(true);        
        a1.printInfo("LION");         
    }
}
