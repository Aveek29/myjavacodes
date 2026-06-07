public class Recursion11 {
    public static boolean checkIfSorted(int ar[],int idx){
        
        if(idx==ar.length-1){
            return true;
        }
        if(ar[idx]<ar[idx+1]){
             return checkIfSorted(ar, idx+1);

        }
        else{
            return false;
        }
    }
    public static void main(String[] args) {
        int ar[]={1,2,3,4,5,6,7,9};
        boolean a=checkIfSorted(ar,0);
        System.out.println(a);
        

            
        }
    }
    

