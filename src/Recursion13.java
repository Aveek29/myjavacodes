import java.util.*;
public class Recursion13 {
    public static boolean map[]=new boolean[26];
    public static void removeDuplicates(String str,int idx,String newstr){
        if(idx==str.length()){
            System.out.println(newstr);
            return;
        }
        char currchar=str.charAt(idx);
        if(map[currchar - 'a']==true){
            removeDuplicates(str, idx+1, newstr);
        }
        else{
            newstr+=currchar;
            map[currchar-'a']=true;
            removeDuplicates(str, idx+1, newstr);
        }
    }
    public static void main(String[] args) {
        try(Scanner sc=new Scanner(System.in)){
            System.out.println("enter a string = ");
            String str=sc.nextLine();
            String newstr="";
            int idx=0;
            removeDuplicates(str,idx,newstr);

        }
    }
    
}
