public class Linkedlist1 {
    private int size;

    public Linkedlist1() {
        size=0;
    }
    

    
    Node head;
    class Node{ 
        String data;
        Node next;
        
        Node(String data){
           
            this.data=data;
            this.next=null;

        }

    }
    
    public void insertBeg(String data){
        Node newnode=new Node(data);
       
        size++;
        if(head==null){
            head=newnode;
            return;
        }
        newnode.next=head;
        head=newnode;
        

    }
    public void insertLast(String data){
        size++;
        Node newnode=new Node(data);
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
    public void printLinkedList(){
        if(head==null){
            System.out.println("EMPTY LIST");
            return;
        }
        Node CurrNode=head;
        while(CurrNode.next!=null){
            System.out.print(CurrNode.data + "-> ");
            CurrNode=CurrNode.next;
        }
        System.out.print(CurrNode.data + "-> ");
        System.out.print( " null");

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
    public void deletelast(){
        if(head==null){
            System.out.println("EMPTY LIST");
            return;
        }
        size--;
        if(head.next==null){
            head=null;
            return ;




    }
         Node last=head;
         Node secondlast=null;
         while(last.next!=null){
         secondlast=last;
         last=last.next;
    }
    
        if(secondlast!=null){
        secondlast.next=null;

        }
        
    }
    public void getSize(){
        System.out.println("NUMBER OF NODES -> "+size);
    }
    
    public static void main(String[] args) {
        
        Linkedlist1 list1=new Linkedlist1();
        list1.insertBeg("THIS");
        list1.insertLast("IS ");
        list1.insertLast("THE ");
        list1.insertLast("LINKED ");
        list1.insertLast("LIST");
        list1.printLinkedList();
        System.out.println();
        list1.deleteFirst();
        list1.deletelast();
        list1.printLinkedList();
        list1.insertBeg("THIS");
        list1.insertLast("IS ");
        list1.insertLast("THE ");
        list1.insertLast("LINKED ");
        list1.insertLast("LIST");
        System.out.println();
        list1.printLinkedList();
        System.out.println();
        list1.getSize();




     
        
        
    }
    
}
