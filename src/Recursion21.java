import java.util.*;
public class Recursion21 {
    public static void printAllSubset(ArrayList<Integer> subset){
        for(int i=0;i<(subset.size());i++){
           System.out.print(subset.get(i)+" ");
        }
        System.out.println();
        
        
        

        
    }
    

    public static void findSubset(int n,ArrayList<Integer> subset){
        if(n==0){
            printAllSubset(subset);
            return;
        }
        
        subset.add(n);
        findSubset(n-1, subset);
        
        subset.remove((subset.size()-1));
        findSubset(n-1, subset);
    }
    
    public static void main(String[] args) {
        try(Scanner sc=new Scanner(System.in)){
            System.out.println("ENTER NATURAL NUMBER FOR SUBSET = ");
            int n=sc.nextInt();
            ArrayList<Integer> subset=new ArrayList<>();
            findSubset(n,subset);

        }
    }
}
