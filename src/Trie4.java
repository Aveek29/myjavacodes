public class Trie4 {
    
    
    
    
    
    
    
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
     static int countNodeByRecursion(Node root){
        if(root==null){
            return 0;
        }
        int count=0;
        for(int i=0;i<26;i++){
            if(root.children[i]!=null){
                count = count + countNodeByRecursion(root.children[i]);
            }
        }
        return count +1 ;

    }
    
    
    
    
    
    public static void main(String[] args) {
       String key="ababa";
       for(int i=0;i<key.length();i++){
         String suffix=key.substring(i); 
         insertInTrie(suffix);
       }
       
       
       System.out.println(countNodeByRecursion(root));

       


    }
}




