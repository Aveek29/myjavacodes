



 
 
 
abstract class  Animal{
 
    Animal(){
        System.out.println("YOU ARE CREATING A ANIMAL");
    }

    


}
class Horse extends Animal{
  
    public void walk(){
        System.out.println("WALKS ON FOUR LEGS");
    }
    Horse(){
        System.out.println("you created horse");

    }


}
class Tota extends Animal{
    public void walk(){
        System.out.println("IT flies");
    }
    public String hobby;
    public void hobby(String hobby){
        this.hobby=hobby;
        System.out.println(this.hobby);
    }
    Tota(){
        System.out.println("YOU CREATED TOTA\nNAKHRE DIKHANE WALA");
    }

}
class Bakri extends Animal{
    public void walk(){
        System.out.println("WALKS ON TWO LEGS(HUMANOID BAKRU) ");
    }
    Bakri(){
        System.out.println("YOU CREATED BAKRI\nASSIGNMNET NA KARNE WALI");
    }
}
public class Oops10 {
    public static void main(String[] args) {
        Horse h1=new Horse();
        h1.walk();
        Bakri khushi=new Bakri();
        khushi.walk();
        Tota mendy=new Tota();
        mendy.walk();
        mendy.hobby("NAKHRE ");

        
    }
    
}
