import java.util.*;
public class infini2 {
  public static void main(String[] args) {
      try(Scanner sc=new Scanner(System.in)){
      int cp=0;
      int cn=0;
      int c0=0;
      System.out.println("enter    '  421 '    to EXIT");
      while (true) { 
        System.out.println("Enter NUmBer");
        int n=sc.nextInt();
        if(n==421){
            break;
        }
        else if(n>0){
            cp=cp+1;
        }
        else if(n<0){
            cn=cn+1;
        }
        else{
            c0=c0+1;
        }
        
      }
        System.out.println("number of positive = "+cp);
        System.out.println("number of negative = "+cn);
        System.out.println("number of zeros = "+c0);
        System.out.println("xxTHANK YOUxx");
     }
    }
  }    

