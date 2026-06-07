import java.util.Calendar;
public class Calenderc {
    public static void main(String[] args) {
        String month []={"JAN","FEB","MARCH","APRIL","MAY","JUNE","JULY","AUGUST","SEPTEMBER","OCTOBER","NOVEM","DECEMBER"};
        Calendar cal=Calendar.getInstance();
        System.out.println("THE DATE IS : ");
        System.out.println(month[cal.get(Calendar.MONTH)]);
        System.out.println(""+cal.get(Calendar.DATE)+ "  ");
        System.out.println( cal.get(Calendar.YEAR));

        
    }
    
}
