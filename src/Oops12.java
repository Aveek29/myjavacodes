


class Student{
    String name;
    static String school;
    public static void changeSchool(){

        school="SHPS";
    }
}
public class Oops12 {
    public static void main(String[] args) {
        Student s1=new Student();
        s1.name="AVEEK";
        Student.changeSchool();
        
       
        
        
       
        System.out.println(s1.name+ "\n"+Student.school );
    }

    
}
