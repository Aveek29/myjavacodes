







import java.util.*;
class Student{
    String name;
    int    age;
    public  void printInfo(String name,int age){
        System.out.println("NAME-> "+ this.name);
        System.out.println("AGE -> "+ this.age);

    }
    public void printInfo(String name){
        System.out.println("NAME-> "+ this.name);

    }
    public void printInfo(int age){
        System.out.println("AGE -> "+ this.age);

       

    }
    Student(){
     
    }

    

    }
    
    

public class Oops5 {
    public static void main(String[] args) {
        try(Scanner sc=new Scanner(System.in)){
            System.out.print("ENTER NAME-> ");
            String name1=sc.nextLine();
            System.out.print("ENTER AGE-> ");
            int age1=sc.nextInt();
       
            
            
            Student s1=new Student();
            s1.name=name1;
            s1.age=age1;
            
            s1.printInfo(age1);
            s1.printInfo(name1,age1);
            s1.printInfo(name1);
    
    

    
    
 }


}
}
