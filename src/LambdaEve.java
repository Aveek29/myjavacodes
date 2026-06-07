import java.util.*;
@FunctionalInterface
interface S {
   
   
    void print_require();

}

public class LambdaEve {
  

    public static void main(String args[]){
          List<Integer> lst=new ArrayList<>();
          List<Integer> lst_even=new ArrayList<>();
          List<Integer> lst_odd=new ArrayList<>();
          lst.add(5);
          lst.add(4);
          lst.add(7);
          lst.add(41);
          lst.add(54);
          lst.add(45);
          lst.add(51);
          lst.add(415);
          lst.add(541);
          lst.add(9745);
          lst.add(45455);
          lst.add(5455);


          S  s = () ->{
           
           
            for(int a:lst){
                if((a%2)==0){
                    lst_even.add(a);
                }
                else{
                    lst_odd.add(a);
                }
           
            }
             System.out.println("EVEN ELEMENTS FROM LIST ARE :  "+lst_even);
             System.out.println("ODD ELEMENTS FROM LIST ARE :  "+lst_odd);



          };


          s.print_require();


          
    
}


}
