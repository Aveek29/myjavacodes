import java.util.*;
public class LinkedList2 {
    private int size;
    Node head;
    LinkedList2(){
        size=0;

    }
   public class Node{
        String data;
        Node next;
        Node(String data){
            this.data=data;
            this.next=null;
        }
    }
    
    public void insertBeg(String data){
        Node newnode=new Node( data);
         size++;
        if(head==null){
            head=newnode;
            return;
        }
        newnode.next=head;
        head=newnode;


    }
    
    public void insertLast(String data){
        Node newnode=new Node(data);
        size++;
        if(head==null){
            head=newnode;
            return;

        }
        Node currnode=head;
        while(currnode.next!=null){
            currnode=currnode.next;
        }
        
        currnode.next=newnode;

        }
        
        public void deleteFirst(){
            if(head==null){
                System.out.println("EMPTY LIST");
                return;
            }
            size--;
            if(head.next==null){
                head=null;
                return;
            }
            head=head.next;


        }
        public void deleteLast(){
            if(head==null){
                System.out.println("EMPTY LIST ");
                return;
            }
            size--;
            if(head.next==null){
                head=null;
                return;
            }
            Node lastnode=head;
            Node secondLastNode=null;
            while(lastnode.next!=null){
                secondLastNode=lastnode;
                lastnode=lastnode.next;
            }
            if(secondLastNode!=null){
                secondLastNode.next=null;
            }
        }
        public void printList(){
            if(head==null){
                System.out.println("EMPTY LIST");
            }
            Node currNode=head;
            while(currNode!=null){
                System.out.print(currNode.data+" -> ");
                currNode=currNode.next;
            }
            System.out.println("NULL");

        }
        public void printSize(){
            System.out.println("SIZE OF LINKED LIST-> "+size);
        }
        public void reverseLl(){
            if(head==null||head.next==null){
                return;
            }
            Node prevNode=head;
            Node currNode=head.next;
            while(currNode!=null){
                Node nextNode=currNode.next;
                
                currNode.next=prevNode;
                
                prevNode=currNode;
                currNode=nextNode;
            }
            head.next=null;
            head=prevNode;

        }
        
        public Node reverseRecursion(Node head){
            if(head==null||head.next==null){
                return head;
            }
            Node newhead =  reverseRecursion(head.next);
            head.next.next=head;
            head.next=null;
            
            return newhead;
        }
        public Node deleteNodeFromLast(Node head, int n) {
            if (head == null) {
                System.out.println("EMPTY LIST");
                return null;
            }
        
            
            int sizeOfLL = 0;
            Node currNode = head;
            while (currNode != null) {
                currNode = currNode.next;
                sizeOfLL++;
            }
        
            
            if (n <= 0 || n > sizeOfLL) {
                System.out.println("INVALID SIZE (OUT OF BOUNDS) ->> NO ACTIONS PERFORMED");
                return head; 
            }
        
            
            int indexOfPrevNode = sizeOfLL - n; 
            Node prevNode = null;
            Node currNode1 = head;
        
            for (int i = 0; i < indexOfPrevNode; i++) {
                prevNode = currNode1;
                currNode1 = currNode1.next;
            }
        
            
            if (prevNode == null) {
                head = head.next; 
            } else {
                prevNode.next = currNode1.next; 
            }
        
            size--; 
            return head; 
        }
        
        
        public boolean isLlPallendrome(){
            if(head==null||head.next==null){
                return true;
            }

             
            Node middle=findMiddle();
            
            Node secondHalfStart=reverseSecondHalf(middle);
            
            Node firstHalfStart=head;
            
            Node seconfHalfRestore=secondHalfStart;
            while(secondHalfStart!=null){
                if(firstHalfStart.data.compareTo(secondHalfStart.data)!=0 ){
                    return false;
                }
                firstHalfStart=firstHalfStart.next;
                secondHalfStart=secondHalfStart.next;
                
                
            }
            
             
            reverseSecondHalf(seconfHalfRestore);
            if (middle != null) {
                middle.next = seconfHalfRestore; 
            }
            
            
            
            return true;
       


        }
        public Node reverseSecondHalf(Node middle){
            if(middle==null||middle.next==null){
                return middle;
                
            }
            Node prevNode=middle;
            Node CurrNode=middle.next;
            while(CurrNode!=null){
                Node nextNode=CurrNode.next;
                CurrNode.next=prevNode;
                
                prevNode=CurrNode;
                CurrNode=nextNode;
            

        }
        middle.next=null;
        return prevNode ;


    
        }
        public Node findMiddle(){
            
            Node turtle=head;
            Node hare=head;
            while(hare!=null && hare.next!=null){
                turtle=turtle.next;
                hare=hare.next.next;

            }
            return turtle;   
        }

    public static void main(String[] args) {
        try(Scanner sc=new Scanner(System.in)){
            System.out.println("ENTER DATA -> ");
            String data=sc.nextLine();
            LinkedList2 list2=new LinkedList2();
            list2.insertBeg(data);
            list2.printList();
            list2.printSize();
            list2.insertLast("abc");
            list2.printList();
            list2.printSize();
            list2.insertBeg("XYZ");
            list2.printList();
            list2.printSize();
            list2.insertLast("ABC");
            list2.printList();
            list2.printSize();
            list2.insertLast("abc");
            list2.printList();
            list2.printSize();
            list2.insertBeg("DEMO");
            list2.printList();
            list2.printSize();
            list2.deleteFirst();
            list2.printList();
            list2.printSize();
            list2.deleteLast();
            list2.printList();
            list2.printSize();
            list2.reverseLl();
            list2.printList();
            list2.printSize();
            
            list2.head=list2.reverseRecursion(list2.head);
            list2.printList();
            list2.printSize();
            
            System.out.println("ENTER NODE NUMBER FROM LAST->");
            int n=sc.nextInt();
            list2.head=list2.deleteNodeFromLast(list2.head, n);
            list2.printList();
            list2.printSize();
            System.out.println("PALLENDROME-->>>>  "+ list2.isLlPallendrome());
            list2.printList();
            list2.printSize();

           


        }
    }
    
    
}

