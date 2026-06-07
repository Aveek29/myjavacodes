import java.util.*;
public class Base65 {
    public static void main(String[] args) {
        String original = "HelloWorld";
        
        
        String encoded = Base64.getEncoder().encodeToString(original.getBytes());
        System.out.println("Encoded: " + encoded);
        
        
        byte[] decodedBytes = Base64.getDecoder().decode(encoded);
        String decoded = new String(decodedBytes);
        System.out.println("Decoded: " + decoded);
        
    }
    
}
