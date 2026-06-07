import java.util.*;
public class StrR {
    public static void main(String[] args) {
        try(Scanner sc=new Scanner(System.in)){
            System.out.println("ENTER A STRING ");
            String ar=sc.nextLine();
            String op="";
            for(int i=0;i<(ar.length());i++){
                if(ar.charAt(i)=='a'){
                    op=op +'t';

                }
                else{
                    op=op+ar.charAt(i);
                }
            }
            System.out.println(op);
        
            
           
               
            }
        
            


        }
    }
    
