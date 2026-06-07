import java.util.*;
public class Binaryseacrh {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int ar[]={1,2,3,4,5,6,7,8,9,10};
        int low=0;
        int high=ar.length-1;
        int mid;
        System.out.println("ENTER ELEMENT TO BE SEARCHED = ");
        int ele=sc.nextInt();
        int pos=-1;
        sc.close();
        while(low<=high){
            mid=(low+high)/2;
            if(ar[mid]==ele){
                pos=mid;
                break;
            }
            else if(ar[mid]>ele){
                high=mid-1;
            }
            else {
                low=mid+1;

            }

            }
            if(pos!=-1){
                System.out.println("ELEMENT FOUND AT "+ pos+" INDEX OF ARRAY");

            }
            else{
                System.out.println("ELEMENT NOT FOUND");
            }
            sc.close();
        }


        
    }

