

import java.util.*;
class Student{
    String name;
    int    age;
    public  void printInfo(){
        System.out.println(this.name);
        System.out.println(this.age);

    }
    
    Student(String name1,int age1){
        this.name=name1;
        this.age=age1;

        

    }
}
public class Oops3 {
    public static void main(String[] args) {
        try(Scanner sc=new Scanner(System.in)){
            System.out.print("ENTER NAME-> ");
            String name1=sc.nextLine();
            System.out.print("ENTER AGE-> ");
            int age1=sc.nextInt();
        
    
    Student s1=new Student(name1,age1);
     
     s1.printInfo();
        
    }
    

    

 }


}