import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Scanner;
public class Hasmap1 {
    public static void main(String[] args) {
        HashMap<String,Integer> map=new HashMap<>();
        
        
        
        map.put("INDIA",150);
        map.put("CHINA",140);
        map.put("PORTUGAL",20);
        map.put("ARGENTINA",10);
        map.put("RUSSIA",20);
        map.put("ENGLAND",51);
        map.put("NETHERLANDS",16);
        map.put("CROATIA",15);
        map.put("SPAIN",11);
        map.put("URUGUAY",25);
        map.put("FRANCE",14);
        map.put("MEXICO",47);
        map.put("US",65);
        map.put("BRAZIL",37);
        map.put("AUSTRALIA",150);
        map.put("SOUTH AFRICA",5);
        map.put("WALES",2);
        map.put("HUNGARY",24);
        map.put("ITALY",26);
        map.put("SWITZERLAND",28);
        map.put("NORWAY",12);
        System.out.println(map);
        
        if(map.containsKey("RUSSIA")){
            System.out.println("YES RUSSIA EXISt");
        }
        System.out.println(map.get("INDIA"));
        System.out.println(map.get("sri lanka"));
        
        for(Map.Entry<String,Integer> e:map.entrySet()){
            System.out.println(e.getKey());
            System.out.println(e.getValue());

        }
        System.out.println("");
        
        HashSet<String> keys=new HashSet<>();
        keys.addAll(map.keySet());
        for(String key:keys){
            System.out.println("key -> " +key +" : "+"Value -> "+ map.get(key));
        }
        
        map.remove("US");
        System.out.println(map);
        if(!(map.containsKey("US"))){
            System.out.println("KEY US IS DELETED");

        }
        System.out.println(map.size());
        try(Scanner sc=new Scanner(System.in)){
         String country;
         int population;
         String chr;

         System.out.println("ENTER KEY VALUE MAPPPING IN HASHMAP");
         System.out.println("ENTER '@' TO EXIST");
         while(true){
            System.out.println("ENTER CHR");
            chr=sc.next();
            if((chr.compareTo("@")==0)){
                break;
            }
            sc.nextLine();
            
            
            System.out.println("ENTER KEY -> ");
            country=sc.nextLine();
               
            System.out.println("ENTER VALUE ->  ");
            population=sc.nextInt();
            map.put(country,population);

            }
         }
         System.out.println(map);
         

        }
    
        
    }
  
    

