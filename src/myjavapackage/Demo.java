


package myjavapackage;
class Name {
   public  String name;

    public Name() {
    }
}


public class Demo {
    public static void main(String[] args) {
        System.out.println("HEY CREATED A PACKAGE-->> ");
        Name sc=new Name();
        sc.name="PACKAGE CREATED";
        System.out.println(sc.name);
    }
    
}
