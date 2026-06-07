import java.util.*;
public class Str1 {
    public static void main(String[] args) {
      try(Scanner sc=new Scanner(System.in)){
        String a="abc";
        System.out.println(a);
        System.out.println("enter b string = ");
        String b =sc.nextLine();
        System.out.println(b);
        
        
        System.out.println("ENTER FIRST AND LAST NAME ONE AFTER ANOTHER");
        String fn=sc.nextLine();
        String ln=sc.nextLine();
        System.out.println(fn +" " +ln);
        
        System.out.println(fn.length());
       
       for(int i=0;i<ln.length();i++){
        System.out.println(ln.charAt(i));
       }
      
      
      
      String str11=sc.nextLine();
      String str22=sc.nextLine();
      if(str11.compareTo(str22)==0){
        System.out.println("equal");

      }
      else if(str11.compareTo(str22)>0){ 
        System.out.println("STRING 1 IS BIG");

      }
      else{
        System.out.println("STRING 2 IS BIG");
      }
      
      
      
      
      String abc="abcuwgdwudg";
      String bcc=abc.substring(2,abc.length());
      System.out.println(bcc);
      
      

      
        

        

     }

    }
}  

