import java.util.Date;
public class Date2 {
    public static void main(String[] args) {
        Date date=new Date();
        System.out.println("CURRENT DATE AND TIME IS : "+date);
        long ms =date.getTime();
        System.out.println("the number of miliseconds elapsed since jan 1 1970 is :"+ms);

        
    }
    
}
