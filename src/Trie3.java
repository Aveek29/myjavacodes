public class Trie3 {
    
    
    
    
    
    
    
    static class Node{
        Node  children [];
        boolean eow ;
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
    public static boolean startswith(String prefix){
        Node cuNode=root;
        for(int i=0;i<prefix.length();i++){
            int idx=prefix.charAt(i)-'a';
            if(cuNode.children[idx]==null){
                return false;
            }
            cuNode=cuNode.children[idx];
        }
        return true;

    }
    
    
    
    
    public static void main(String[] args) {
        String word[]={"i","like","sam","samsung","mobile","ice"};
        
        for (String word1 : word) {
            insertInTrie(word1);
        }
        
        String prefix="li";
        
        System.out.println(startswith(prefix));
        



    }
}







