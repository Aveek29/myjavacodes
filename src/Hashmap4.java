import java.util.*;
public class Hashmap4 {
    public static void findUnionOfArray(int ar1[],int ar2[],int n1,int n2){
        HashSet<Integer> set=new HashSet<>();
        
        
        
        
        for(int i=0;i<n1;i++){
            set.add(ar1[i]);
        }
        for(int j=0;j<n2;j++){
            set.add(ar2[j]);
        }
        System.out.println("SIZE OF UNION OF ARRAYS  -->> ");
        System.out.println(set.size());
        System.out.println("ELEMENTS IN UNION OF TWO ARRAYS ->> ");
        System.out.print(set + " ");

    
    }
    public static void main(String[] args) {
        try(Scanner sc=new Scanner(System.in)){
            int n1;
            System.out.println("ENTER SIZE OF ARRAY ONE ->  ");
            n1=sc.nextInt();
            int ar1[]=new int[n1];
            int n2;
            System.out.println("ENTER SIZE OF ARRAY 2-> ");
            n2=sc.nextInt();
            int ar2[]=new int[n2];
            System.out.println("ENTER ELEMENTS IN ARRAY 1-> ");
            for(int i=0;i<n1;i++){
                int l1=i+1;
                System.out.println("ENTER "+ l1 +" ELEMENT OF ARRAY-> ");
                ar1[i]=sc.nextInt();
            }
            System.out.println("ENTER ELMENTS IN ARRAY 2-> ");
            for(int i=0;i<n2;i++){
                int l1=i+1;
                System.out.println("ENTER "+ l1 +" ELEMENT OF ARRAY-> ");
                ar2[i]=sc.nextInt();
            }
            System.out.println("UNION OF ARRAY 1 AND ARRAY 2 -> ");
            findUnionOfArray(ar1,ar2,n1,n2);
           
        }
        
    }
    
}
