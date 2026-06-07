import java.util.*;
public class Hashmap6 {
    
    public static String getStartOfJourney(HashMap<String,String> ticketsmap){
        HashMap<String,String> revmap =new HashMap<>();
        for(String key:ticketsmap.keySet()){
            
            
            revmap.put(ticketsmap.get(key),key);
        }
        
        for(String key: ticketsmap.keySet()){
            if(!(revmap.containsKey(key))){
                 return key;
            }
        }
        return null;
        

    }
    public static void main(String[] args) {
        HashMap<String,String> ticketsmap =new HashMap<>();
        ticketsmap.put("Chennai", "Bengaluru");
        ticketsmap.put("Mumbai", "Delhi");
        ticketsmap.put("Goa", "Chennai");
        ticketsmap.put("Delhi", "Goa");
        String start=getStartOfJourney(ticketsmap);
        while(ticketsmap.containsKey(start)){
            
            System.out.print(start+"-> ");
            
            start=ticketsmap.get(start);  
        }
        
        System.out.print(start);

        
    }
    
}
