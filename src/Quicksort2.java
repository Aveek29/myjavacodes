import java.util.*;

public class Quicksort2 {
    public static int partitionOfPivot(int ar[], int low, int high) {
        int pivot = ar[high]; 
        int i_partition = low - 1; 

        for (int j = low; j < high; j++) {
            if (ar[j] < pivot) { 
                i_partition++;
                
                int temp = ar[i_partition];
                ar[i_partition] = ar[j];
                ar[j] = temp;
            }
        }
        
        i_partition++;
        int temp = ar[i_partition];
        ar[i_partition] = pivot;
        ar[high] = temp;

        return i_partition; 
    }

    public static void quickSortArray(int ar[], int low, int high) {
        if (low < high) {
            int pivotidx = partitionOfPivot(ar, low, high);
            
            quickSortArray(ar, low, pivotidx - 1);
            
            quickSortArray(ar, pivotidx + 1, high);
        }
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("ENTER SIZE OF ARRAY TO SORT--> ");
            int n = sc.nextInt(); 
            int ar[] = new int[n]; 
            System.out.println("ENTER ELEMENTS IN ARRAY...... ");
            for (int i = 0; i < n; i++) {
                System.out.print("ENTER " + (i + 1) + " ELEMENT OF ARRAY->> ");
                ar[i] = sc.nextInt();
            }

            System.out.println("ARRAY BEFORE QUICK SORT..... ");
            for (int j = 0; j < n; j++) {
                System.out.println((j + 1) + " Element of ARRAY = " + ar[j]);
            }

            
            quickSortArray(ar, 0, n - 1);

            System.out.println("ARRAY AFTER SORTING ----> ");
            for (int j = 0; j < n; j++) {
                System.out.println((j + 1) + " Element of ARRAY = " + ar[j]);
            }
        }
    }
}
