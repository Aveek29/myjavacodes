import java.util.*;
public class Bactracking1 {
    public static void printPermutationOfStr(String str,String permString,int idx) {
        if(str.length()==0){
            System.out.println(permString);
            return;
        }
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            
            String newstr=str.substring(0,i)+str.substring(i+1);
            
            printPermutationOfStr(newstr, permString+ch, idx+1);
        }
        
    }
    public static void main(String[] args) {
        try(Scanner sc=new Scanner(System.in)){
            System.out.print("ENTER A STRING TO FIND PERMUTATIONS -->> ");
            String str=sc.nextLine();
            String permString="";
            int idx=0;
            System.out.println("NUMBER OF POSSIBLE PERMUTATION ----->>>  ");
            printPermutationOfStr(str, permString, idx);

        }
    }
    
}
