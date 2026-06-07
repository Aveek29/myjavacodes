import java.util.*;
public class Recursion12 {
    public static void moveCharAtLast(String str,String newstr,int count,char ch,int idx){
        if(idx==str.length()){
          for(int i=0;i<count;i++){
            newstr+=ch;
            
          }
          System.out.println(newstr);
          return;
        }
        char currchar = str.charAt(idx);
        if(currchar==ch){
            count++;
            moveCharAtLast(str, newstr, count, ch, idx+1);
        }
        else{
            newstr+=currchar;
            moveCharAtLast(str, newstr, count, ch, idx+1);
        }

        


    }
    public static void main(String[] args) {
        try(Scanner sc=new Scanner(System.in)){
            System.out.println("ENTER A STRING  = ");
            String str=sc.nextLine();
            System.out.println("ENTERED STRING "+str);
            String newstr="";
            int  count=0;
            int idx=0;
            System.out.println("ENTER A CHARACTER = ");
            String abc=sc.next();
            if(abc.length()==1){
                char ch=abc.charAt(0);
                moveCharAtLast(str, newstr, count, ch, idx);
                
            }
            else{
                System.out.println(" ENTER SINGLE CHARACTER ONLY");
            }


            



        
        }
    }
    
}
