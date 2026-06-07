import java.util.*;
public class Recursion17 {
    public static void printPermutation(String str,String permutation){
        if(str.length()==0){
            System.out.println(permutation);
            return;
        }
        for(int i=0;i<str.length();i++){
            char currchar=str.charAt(i);
            
            String newstr=str.substring(0,i)+str.substring(i+1);
            printPermutation(newstr, permutation+currchar);
        }
    }
    public static void main(String[] args) {
        try(Scanner sc=new Scanner(System.in)){
            System.out.println("enter a string = ");
            String str=sc.nextLine();
            String permutation="";
            printPermutation(str,permutation);
            
        }
    }
    
}
