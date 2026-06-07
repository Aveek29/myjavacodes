

class Student{
    String name;
    int    age;
    public  void printInfo(){
        System.out.println(this.name);
        System.out.println(this.age);

    }
    
    Student(){
        System.out.println("CALLED CONSTRUCTOR");
        

    }
}
public class Oops2 {
    public static void main(String[] args) {
        
    
    Student s1=new Student();
    s1.name="BAKRU";
    s1.age=18;
    s1.printInfo();
        
    }
    

    
    
}
