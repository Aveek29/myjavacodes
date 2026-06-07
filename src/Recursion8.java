

import java.util.*;
public class Recursion8 {
    public static void towerOfHanoi(int n,String sourceT,String helperT,String destinationT){
        if(n==1){
        System.out.println("Disc " + n + " transfered from " + sourceT + " to " + destinationT);
           return; 
        }
        
        towerOfHanoi(n-1, sourceT, destinationT, helperT);
        
        System.out.println("Disc " + n + " transfered from " + sourceT + " to " + destinationT);
        towerOfHanoi(n-1, helperT, sourceT, destinationT);


    }
        public static void main(String[] args) {
        try(Scanner sc=new Scanner(System.in)){
            System.out.println("ENTER NUMBER OF INPUT DISC = ");
            int n=sc.nextInt();
            
            towerOfHanoi(n,"SOURCE TOWER","HELPER TOWER","DESTINATION TOWER");


            

        }
    }
    
}

   