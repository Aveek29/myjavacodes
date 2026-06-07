import java.util.*;
public class Recursion10 {
    
    public static int first=-1;
    public static int last=-1;
    public static void checkOccurence(String  str, char ch ,int idx){
        if(idx==str.length()){
            System.out.println("FIRST OCCURENCE = "+first);
            System.out.println("LAST OCCURENCE = "+last);
            return;
        }
        if(str.charAt(idx)==ch){
            if(first==-1){
                first=idx;
            }
            
            
              last=idx;
            
            
        }
        
        checkOccurence(str, ch, idx+1);
        

    }
    public static void main(String[] args) {
        try(Scanner sc=new Scanner(System.in)){
            System.out.println("ENTER A STRING ----> ");
            String str =sc.nextLine();
            System.out.println("ENTER  SINGLE CHARACTER TO KNOW FIRST AND LAST OCCURENCE = ");
            String abc = sc.next();
            int idx=0;
            if(abc.length()==1){
                char ch=abc.charAt(0);
                first=-1;
                last=-1;
                checkOccurence(str,ch,idx);
            }
            else{
                System.out.println("ENTER SINGLE CHARACTER ONLY ");
            }
            
            


        }
    }
    
}
