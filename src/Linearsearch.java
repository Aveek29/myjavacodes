import java.util.*;
public class Linearsearch {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size of array = ");
        int n=sc.nextInt();
        int pos=-1;
        int ar[]=new int[n];
        for(int i=0;i<n;i++){
            int l=i+1;
            System.out.println("ENTER " + l + " ELEMENT OF ARRAY = ");
            ar[i]=sc.nextInt();

        }
        System.out.println("Enter element to be searched = ");
        int ele=sc.nextInt();
        sc.close();
        for(int j=0;j<n;j++){
            if(ar[j]==ele){
                pos=j;
                break;
            }
        }
        if(pos!=-1){
            System.out.println("ELEMENT IS FOUND AT " + pos + " INDEX OF ARRAY");
        }
        else{
            System.out.println("ELEMENT NOT FOUND");
        }
        sc.close();

    }
    
}
