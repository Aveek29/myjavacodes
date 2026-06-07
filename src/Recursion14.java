import java.util.*;
public class Recursion14 {
    public static void printSubsequencesOfStr(String str,String newstr,int idx){
        if(idx==str.length()){
            System.out.println(newstr);
            return;
        }
        char currchar=str.charAt(idx);
        
        printSubsequencesOfStr(str, newstr+currchar, idx+1);
        
        printSubsequencesOfStr(str, newstr, idx+1);
    }
    public static void main(String[] args) {
        try(Scanner sc= new Scanner(System.in)){
            System.out.println("enter a string = ");
            String str=sc.nextLine();
            String newstr = "";
            int idx=0;
            printSubsequencesOfStr(str,newstr,idx);



        }
    }
    
}
