import java.util.*;
public class Str3 {
    public static void main(String[] args) {
        try(Scanner sc=new Scanner(System.in)){
            System.out.println("ENTER A STRING ");
            String a=sc.nextLine();
            int i;
            String op ="";
            for(i=0;i<a.length();i++){
                if(a.charAt(i)=='@'){
                    op=op+"";
                }
                else{
                    op=op+a.charAt(i);
                }

            }
            System.out.println(op);

        }
    }
    
}
