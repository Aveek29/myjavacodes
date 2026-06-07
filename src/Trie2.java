public class Trie2 {
    
    
    
    
    
    
    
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
    public static boolean wordBreak(String key){
        if(key.length()==0){
            return true;
        }
        for(int i=1;i<=key.length();i++){
            String firsString=key.substring(0,i);
            String SecondString=key.substring(i);
            if(searchInTrie(firsString) &&(wordBreak(SecondString))){
                return true;
            }
        }
        return false;
    }
    
    
    public static void main(String[] args) {
        String word[]={"i","like","sam","samsung","mobile","ice"};
        
        for (String word1 : word) {
            insertInTrie(word1);
        }
        
        String key="ilikesamsung";
        System.out.println(wordBreak(key));




    }
}
