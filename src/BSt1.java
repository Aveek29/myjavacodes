import java.util.ArrayList;










 
 
public class BSt1 {
    static class Node{
        int data;
        Node  leftchild;
        Node  rightchild;
        Node(int data){
            this.data=data;
            leftchild=null;
            rightchild=null;
        }
        public static  Node bulidBst(Node root,int val){
            Node newNode=new Node(val);
            if(root==null){
                root=newNode;


            }
            
            if(root.data>val){
                
                root.leftchild=bulidBst(root.leftchild, val);
            }
            
            if(root.data<val){
                root.rightchild=bulidBst(root.rightchild, val);
            }
            return root;

        }
        public static void inOrderTraversal(Node root){
            if(root==null){
                return ;
            }
            
            inOrderTraversal(root.leftchild);
            System.out.print(root.data+" ");
            inOrderTraversal(root.rightchild);

        }
        public static boolean searchNode(Node root,int key){
            if(root==null){
              return false;
            }
            if(root.data>key){
             return  searchNode(root.leftchild, key);
           
            }
            else if(root.data==key){
                return true;
            }
            else{
                return searchNode(root.rightchild, key);
            }
        }
        
        public static Node deleteNode(Node root,int val){
            
            if(root==null){
             return root;
            }
            
            if(root.data>val){
                root.leftchild=deleteNode(root.leftchild, val);
            }
            
            else if(root.data<val){
                root.rightchild=deleteNode(root.rightchild, val);
            }
            else{
               
               if(root.leftchild==null && root.rightchild==null){
                     return null;
               }
               
               if(root.rightchild==null){
                return root.leftchild;
               }
               else if(root.leftchild==null){
                return root.rightchild;
               }

               
               Node IOS=returnIos(root.rightchild);
               root.data=IOS.data;
               root.rightchild= deleteNode(root.rightchild, IOS.data);
              

            }
           
            return root;
           

        }
        public static Node returnIos(Node root){
            while(root.leftchild!=null){
                root=root.leftchild;
            }
            return root;
            

                

        }

      public static void printInRange(Node root,int X ,int Y){
        if(root==null){
            return;
        }



        if(root.data>=X && root.data<=Y){
            
            printInRange(root.leftchild, X, Y);
            System.out.print(root.data+" ");
            printInRange(root.rightchild, X, Y);

        }
        else if(root.data >= Y){
            printInRange(root.leftchild, X, Y);
        }
        else {
          printInRange(root.rightchild, X, Y);
        }

      }  
      public static void root2LeafPath(Node root,ArrayList<Integer> path){
        if(root==null){
            return;
        }
        
        path.add(root.data);
        if(root.leftchild==null && root.rightchild==null){
            printPath(path);

        }
        else{
            
          root2LeafPath(root.leftchild, path);
          root2LeafPath(root.rightchild, path);
        }
        path.remove(path.size()-1);

      }
      
      public static void printPath(ArrayList<Integer> path){
        for(int i=0;i<path.size();i++){
            System.out.print(path.get(i)+"-> ");
        }
        System.out.println();
      }
        
    }
    public static void main(String[] args) {
        int val[]={5,1,3,4,2,7,6,13,12,19,21};
        Node root=null;
        for(int i=0;i<val.length;i++){
            root=Node.bulidBst(root,val[i]);
        
        }
        Node.inOrderTraversal(root);
        System.out.println("");
        if(Node.searchNode(root, 19)){
            System.out.println("found-> ");

        }
        else{
            System.out.println("NOT FOUND-> ");
        }
        System.out.println("");
        root=Node.deleteNode(root, 19);
       
        System.out.println();
        System.out.println("Inorder Traversal after deletion of node 19:");
        System.out.println();
        Node.inOrderTraversal(root);
        
        System.out.println(" ");
        System.out.println("PRINT IN RANGE==>>  ");
        
        Node.printInRange(root, 5, 22);
        System.out.println(" ");
        System.out.println("ROOT TO LEAF==>> ");
        BSt1.Node.root2LeafPath(root, new ArrayList<>());
        

        


    }

    
}
