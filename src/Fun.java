import java.util.*;
public class Fun {
    public static void printMyName(String name){
        System.out.println(name);
       
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter name");
        String name=sc.nextLine();
        sc.close();
        printMyName(name);
        sc.close();
    

    }
   
}
