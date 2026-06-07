import java.util.*;

public class Recursion22 { 
    
    public static void reversePrintStr(int idx, StringBuilder newstr, String str, char ch) {
        if (idx == str.length()) {
            
            for (int i = 0; i < str.length(); i++) {
                if (str.charAt(i) == ch) {
                    newstr.append(ch);
                }
            }
            System.out.println("STRING AFTER PUTTING CHARACTER AT LAST---->\n" + newstr);
            return;
        }
        
        char currChar = str.charAt(idx);
        if (currChar != ch) {
            newstr.append(currChar); 
        }
        reversePrintStr(idx + 1, newstr, str, ch);
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("ENTER A STRING ---> ");
            String str = sc.nextLine();
            System.out.println("INPUT STRING ---> " + str);
            StringBuilder newstr = new StringBuilder();
            int idx = 0;
            System.out.println("ENTER A CHARACTER TO PUT AT LAST---->>> ");
            String abc = sc.nextLine();
            if (abc.length() == 1) { 
                char ch = abc.charAt(0);
                reversePrintStr(idx, newstr, str, ch);
            } else {
                System.out.println("ENTER SINGLE CHARACTER ONLY....");
            }
        }
    }
}
