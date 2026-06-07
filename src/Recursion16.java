import java.util.*;
public class Recursion16 {
    public static String[] keypadStrings={".","abc","def","ghi","jkl","mno","pqrs","tu","uvx","yz"};
    public static void printCombinationFunction(String str,String combinatioString,int idx){
        if(idx==str.length()){
            System.out.println(combinatioString);
            return;
        }
        char currenchar=str.charAt(idx);
        String mappString=keypadStrings[currenchar-'0'];
        for(int i=0;i<mappString.length();i++){
            printCombinationFunction(str, combinatioString+mappString.charAt(i), idx+1);

        }
    }
    public static void main(String[] args) {
        try(Scanner sc=new Scanner(System.in)){
            System.out.println("enter a combinationn (1-9) = ");
            String str=sc.nextLine();
            String combinatioString="";
            int idx=0;
            printCombinationFunction(str,combinatioString,idx);
            

        }
        
    }

    
}
