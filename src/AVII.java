import java.util.*;
public class AVII {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("enter name");
            String name=sc.nextLine();
            System.out.println("enter age");
            int age=sc.nextInt();
            if(age>=18){
                
                System.out.println(name);
                System.out.println("valid    "+age);
                
            }
            else{
                
                System.out.println(name);
                System.out.println("under age   "+age);
                
            }
        }
    }
    
}
