import java.util.*;
public class Recursion9 {
    public static void printReverseString(StringBuilder str,int idx){
        if(idx==0){
            System.out.print(str.charAt(idx));
            return;
        }
       
        System.out.print(str.charAt(idx));
     printReverseString(str,idx-1);

    }
    public static void main(String[] args) {
        try(Scanner sc=new Scanner(System.in)){
            System.out.println("ENTER A STRING TO REVERSE = ");
            StringBuilder str=new StringBuilder(sc.nextLine());
            System.out.println("STRING BEFORE REVERSE ---->>\n"+str);
            int idx=str.length()-1;
            System.out.println("STRING  AFTER REVERSE---->>");
            printReverseString(str,idx);


        }
    }
    
}
