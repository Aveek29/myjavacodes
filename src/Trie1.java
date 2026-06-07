public class Trie1 {
    
    
    
    
    
    
    
    static class Node{
        Node  children [];
        boolean eow
        ;
        public Node(){
            children=new Node[26];
            for(int i=0;i<26;i++){
                children[i]=null;
            }
            eow=false;
        }
    }
    
    static  Node root = new Node();
    public static void insertInTrie(String word){
        
        Node crroot=root;
     for(int i=0;i<word.length();i++){
        int idx=word.charAt(i) - 'a' ;
        if(crroot.children[idx]==null){
            crroot.children[idx]=new Node();
        }
        if(i==word.length()-1){
            crroot.children[idx].eow=true;

        }
        crroot=crroot.children[idx];
     }
    }
    
    public static boolean searchInTrie(String key){
        
        Node crroot=root;
        for(int i=0;i<key.length();i++){
            int idx=key.charAt(i)-'a';
            
            if(crroot.children[idx]==null){
                return false;
            }
            
            if(i==key.length()-1 && crroot.children[idx].eow==false){
                return false;
            }
            crroot=crroot.children[idx];
        }
        
        return true;
    }
    
    public static void main(String[] args) {
        String word[]={"the","a","there","their","any"};
        
        for (String word1 : word) {
            Trie1.insertInTrie(word1);
        }
        
        boolean result=Trie1.searchInTrie("a");
        if(result){
            System.out.println("KEY EXIST");
        }
        else{
            System.out.println("KEY DO NOT EXIST");
        }
        
    }
}
