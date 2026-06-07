import java.util.*;
public class circlefunc {
    public static double calculateCircum(int r){
        double circ=2*3.14*r;
        return circ;
        
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter radius = ");
        int r=sc.nextInt();
        sc.close();
        double cir=calculateCircum(r);
        System.out.println("CIRCUMFERENCE IS = "+cir);
        sc.close();
    }
    
}
