public class Trie5 {
    
    
    
    
    
    
    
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
    
    static String findLongestWord(Node root,StringBuilder temp,String ans){
          for(int i=0;i<26;i++){
            if(root.children[i]!=null && root.children[i].eow){
                
                temp.append((char) (i + 'a'));
                String curr=temp.toString();
                if(temp.length() > ans.length()){
                    ans=curr;
                }
                
                ans = findLongestWord(root.children[i], temp,ans);
                
                
                temp.deleteCharAt(temp.length()-1);


            }


        }

        return ans;
    }

    
    
    
    
    public static void main(String[] args) {
      String word []={"a","app","appl","ap","apply","apple","banana"};
        for (String word1 : word) {
            insertInTrie(word1);
        }
       
       StringBuilder temp=new StringBuilder();
       String result=findLongestWord(root, temp, "");
       
       System.out.println(result);
       System.out.println(findLongestWord(root, temp, ""));


       


    }
}
