import java.util.*;
public class Recursion15 {
    public static void printSubsequencesOfStr(String str,String newstr,int idx,HashSet<String> set){
        if(idx==str.length()){
            if(set.contains(newstr)){
                return;
            }
            else{
                System.out.println(newstr);
                set.add(newstr);
                 return;

            }
            
            
        }
        char currchar=str.charAt(idx);
        
        printSubsequencesOfStr(str, newstr+currchar, idx+1,set);
        
        printSubsequencesOfStr(str, newstr, idx+1,set);
    }
    public static void main(String[] args) {
        try(Scanner sc= new Scanner(System.in)){
            System.out.println("enter a string = ");
            String str=sc.nextLine();
            HashSet<String> set=new HashSet<>();
            String newstr = "";
            int idx=0;
            printSubsequencesOfStr(str,newstr,idx,set);



        }
    }
    
}
