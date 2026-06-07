

import java.util.*;
class Student{
    String name;
    int    age;
    public  void printInfo(){
        System.out.println("NAME-> "+ this.name);
        System.out.println("AGE -> "+ this.age);

    }

    
    Student(Student s1){
        System.out.println("CALLED COPY  PARAMETRIC CONSTRUCTOR...");
        this.name=s1.name;
        this.age=s1.age; 
    }
    
    Student(){
        System.out.println("CALLED NON PARAMETRIC CONSTRUCTOR.....");
        
        

    }
    
    
}
public class Oops4 {
    public static void main(String[] args) {
        try(Scanner sc=new Scanner(System.in)){
            System.out.print("ENTER NAME-> ");
            String name1=sc.nextLine();
            System.out.print("ENTER AGE-> ");
            int age1=sc.nextInt();
       
            
            
            Student s1=new Student();
            s1.name=name1;
            s1.age=age1;
            
            Student s2=new Student(s1);

            
            s1.printInfo();
            s2.printInfo();
        
    
    

    
    
 }


}

}