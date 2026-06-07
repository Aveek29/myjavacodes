import java.util.*;
public class Exercise2 {
    public static void main(String args[]){
        

        ArrayList<Integer> lst=new ArrayList<>(10000);
        
        
       
        Random rn=new Random();
        

    
        int size=10_000;
        for(int i=0;i<size;i++){
            lst.add(rn.nextInt(100));
        }


        


        Long star1=System.currentTimeMillis();
        int sum1=lst.stream()
                 .mapToInt(i->i*2)
                 .sum();
        Long end1=System.currentTimeMillis();
       
       
       
       
       
       
       
       



        
        Long star2=System.currentTimeMillis();
        int sum2=lst.parallelStream()
                 .mapToInt(i->i*2)
                 .sum();
        Long end2=System.currentTimeMillis();

        System.out.println("SUM OF SEQUENTIAL OPERATION IS : "+sum1+" in : "+(end1-star1)+" miliseconds".toUpperCase());
        System.out.println("SUM OF SEQUENTIAL OPERATION IS : "+sum2+" in : "+(end2-star2)+" miliseconds".toUpperCase());
        


    }
    
}
