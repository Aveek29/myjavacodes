import java.util.*;
public class Binarytree1 {
    public static  int preOrdSize=0;
    public static  int inOrdSize=0;
    public static  int postOrdSize=0;
    public static  int levelOrdSize=0;

    static class Node{
        
                int data;
                Node leftchild;
                Node rightChild;
                
                Node(int data){
                    this.data=data;
                    leftchild=null;
                    rightChild=null;
        
                }
            }
                static class Binarytree11{
                    static int idx=-1;
                    public  Node buildBinaryTree1(int nodes[]){
                        idx++;
                        if(nodes[idx]==-1  || idx >=nodes.length-1){
                            
                            return null;
                        }
                        
                        Node newnode=new Node(nodes[idx]);
                        
                        newnode.leftchild=buildBinaryTree1(nodes);
                        
                        newnode.rightChild=buildBinaryTree1(nodes);
                        
                        return newnode;
            }
            public  void preOrderTraversalRecursion(Node root){
               if(root==null){
                    return;
                }
                System.out.print(root.data+" ");
                preOrderTraversalRecursion(root.leftchild);
                preOrderTraversalRecursion(root.rightChild);
                
                preOrdSize++;
            }
            public void inOrderTraverseRecursion(Node root){
                if(root==null){
                    return;
                }
                inOrderTraverseRecursion(root.leftchild);
                System.out.print(root.data+" ");
                inOrderTraverseRecursion(root.rightChild);
                
                inOrdSize++;
               
            }
            public void postOrderTraversalRecursion(Node root){
                if(root==null){
                    return;
                }
                
                postOrderTraversalRecursion(root.leftchild);
                
                postOrderTraversalRecursion(root.rightChild);
                
                System.out.print(root.data+" ");
                
                postOrdSize++;
            }
            
            
            public void levelOrderTraversal(Node root){
                if(root==null){
                  
                    return;
                }
                Queue<Node> q1=new LinkedList<>();
                
                q1.add(root);
                q1.add(null);
                while(!(q1.isEmpty())){
                  Node currNode=q1.remove();
                  if(currNode==null){
                    
                    System.out.println(" ");
                    if(q1.isEmpty()){
                        
                        break;
                    }
                    else{
                        q1.add(null);
                    }
                

                  }
                  else{
                    
                    levelOrdSize++;
                    System.out.print(currNode.data+" ");
                    if(currNode.leftchild!=null){
                        q1.add(currNode.leftchild);
                    }
                    if(currNode.rightChild!=null){
                        q1.add(currNode.rightChild);
                    }

                  }
                }

            }
            
            public int countNodesByRecursion(Node root){
                 if(root==null){
                    return 0;
                }
                
                int leftcount=countNodesByRecursion(root.leftchild);
                
                int rightcount=countNodesByRecursion(root.rightChild);
               
               return(leftcount+rightcount+1);
            }
            public int countHeight(Node root){
                if(root==null){
                    return 0;
                }
                int leftHt=countHeight(root.leftchild);
                int rightHt=countHeight(root.rightChild);
                int myht=Math.max(leftHt,rightHt) +1;
              
                return myht;
            }
            public int sumDataNodes(Node root){
                if(root==null){
                    return 0;
                }
                
                int leftdata=sumDataNodes(root.leftchild);
                
                int rightdata=sumDataNodes(root.rightChild);
                return(leftdata + rightdata + root.data);
            }
            
            public int diameterTree(Node root){
                if(root==null){
                    return 0;
                }
                
                
                int leftdiam=diameterTree(root.leftchild);
                
                int rightdiam=diameterTree(root.rightChild);
                int diamWithRoot=  countHeight(root.leftchild) + countHeight(root.rightChild) + 1 ;
                
                int mydiameter=Math.max(Math.max(leftdiam,rightdiam),diamWithRoot);
                return mydiameter;

            }
            
           static class operateTree{
                 int ht;
                 int diam;

            public operateTree(int ht, int diam) {
                this.ht=ht;
                this.diam=diam;
            }
            public static   operateTree printDiam(Node root){
                if(root==null){
                    return new  operateTree(0,0);

                }
                
                operateTree left=printDiam(root.leftchild);
                
                operateTree right=printDiam(root.rightChild);
                
                int leftht=left.ht;
                int rightht=right.ht;
                
                int myht=Math.max(leftht,rightht) +1 ;
                
                int leftdia=left.diam;
                int rightdia=right.diam;
                int rootWithDIa=(leftht  + rightht + 1);
               
                int mydiam=Math.max(Math.max(leftdia,rightdia),rootWithDIa);
                operateTree myinfoTree=new operateTree(myht, mydiam);
                return myinfoTree;




            }
                 
            }
        }
    
    public static void main(String[] args) {
        int nodes[]={1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        Binarytree11 tree=new Binarytree11();
        Node  root=tree.buildBinaryTree1(nodes);
        
        
         System.out.println("PREORDER TRAVERSAL-->> ");
         tree.preOrderTraversalRecursion(root);
         System.out.println();
         
         System.out.println("NUMBER OF NODES-->> "+preOrdSize);
         System.out.println(" ");
         System.out.println("INORDER TRAVERSAL-->> ");
         tree.inOrderTraverseRecursion(root);
         System.out.println();
         
         System.out.println("NUMBER OF NODES-->> "+inOrdSize);
         System.out.println(" ");
         System.out.println("POST ORDER TRAVERSAL-->>");
         tree.postOrderTraversalRecursion(root);
         System.out.println();
         
         System.out.println("NUMBER OF NODES-->> "+postOrdSize);
         System.out.println();
         System.out.println("LEVEL ORDER TRAVERSAL-->>");
         tree.levelOrderTraversal(root);
         System.out.println();
         
         System.out.println("NUMBER OF NODES-->> "+levelOrdSize);
         System.out.println();
         System.out.println("NUMBER OF NODES ->> "+tree.countNodesByRecursion(root));
         System.out.println();
         System.out.println("HEIGHT OF TREE->>  ");
         System.out.println(tree.countHeight(root));
         System.out.println();
         System.out.println("ADDITION OF DATA IN TREE-->>>  ");
         System.out.println(tree.sumDataNodes(root));
         System.out.println();
         System.out.println("LONGEST DIAMETER->> ");
         System.out.println(tree.diameterTree(root));
         System.out.println();

         
         Binarytree11.operateTree treeInfo = Binarytree11.operateTree.printDiam(root);
         System.out.println("Height of Tree (Optimized): " + treeInfo.ht);
         System.out.println("Diameter of Tree (Optimized): " + treeInfo.diam);
       
         

         

        
    }
    
}
