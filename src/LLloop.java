
import java.util.Scanner;

public class LLloop {
    private int size;
    Node head; 

    
    public class Node {
        String data;
        Node next; 

        Node(String data) { 
            this.data = data;
            this.next = null;
        }
    }

    
    LLloop() {
        size = 0;
    }

    
    public void insertBeg(String data) {
        Node newNode = new Node(data);
        size++;
        newNode.next = head;
        head = newNode;
    }

    
    public void insertLast(String data) {
        Node newNode = new Node(data);
        size++;
        if (head == null) {
            head = newNode;
            return;
        }
        Node currNode = head;
        while (currNode.next != null) {
            currNode = currNode.next;
        }
        currNode.next = newNode; 
    }

    
    public void deleteFirst() {
        if (head == null) {
            System.out.println("EMPTY LIST");
            return;
        }
        size--;
        head = head.next; 
    }

    
    public void deleteLast() {
        if (head == null) {
            System.out.println("EMPTY LIST");
            return;
        }
        size--;
        if (head.next == null) {
            head = null; 
            return;
        }
        Node currNode = head;
        while (currNode.next.next != null) {
            currNode = currNode.next;
        }
        currNode.next = null; 
    }

    
    public void printList() {
        if (head == null) {
            System.out.println("EMPTY LIST");
            return;
        }
        Node currNode = head;
        while (currNode != null) {
            System.out.print(currNode.data + " -> ");
            currNode = currNode.next;
        }
        System.out.println("NULL");
    }

    
    public void printSize() {
        System.out.println("SIZE OF LINKED LIST -> " + size);
    }

    
    public void reverseLl() {
        if (head == null || head.next == null) {
            return; 
        }
        Node prevNode = null;
        Node currNode = head;
        while (currNode != null) {
            Node nextNode = currNode.next; 
            currNode.next = prevNode; 
            prevNode = currNode; 
            currNode = nextNode; 
        }
        head = prevNode; 
    }

    
    public Node reverseRecursion(Node head) {
        if (head == null || head.next == null) {
            return head; 
        }
        Node newHead = reverseRecursion(head.next); 
        head.next.next = head; 
        head.next = null; 
        return newHead; 
    }

    
    public void deleteNodeFromLast(int n) {
        if (head == null) {
            System.out.println("EMPTY LIST");
            return;
        }

        int sizeOfList = 0;
        Node currNode = head;
        while (currNode != null) {
            currNode = currNode.next;
            sizeOfList++;
        }

        if (n > 0 && n <= sizeOfList) {
            int indexOfPrevNode = sizeOfList - n; 
            Node prevNode = null;
            currNode = head;

            for (int i = 0; i < indexOfPrevNode; i++) {
                prevNode = currNode;
                currNode = currNode.next;
            }
            if (prevNode == null) { 
                head = head.next; 
            } else {
                prevNode.next = currNode.next; 
            }
            size--;
        } else {
            System.out.println("INVALID SIZE (OUT OF BOUNDS) -> NO ACTIONS PERFORMED");
        }
    }

    
    public boolean isLlPalindrome() {
        if (head == null || head.next == null) {
            return true; 
        }

        
        Node middle = findMiddle();
        
        Node secondHalfStart = reverseSecondHalf(middle);
        
        Node firstHalfStart = head;

        boolean isPalindrome = true;
        Node secondHalfCopy = secondHalfStart; 

        while (secondHalfStart != null) {
            if (!firstHalfStart.data.equals(secondHalfStart.data)) {
                isPalindrome = false;
                break;
            }
            firstHalfStart = firstHalfStart.next;
            secondHalfStart = secondHalfStart.next;
        }

        
        reverseSecondHalf(secondHalfCopy);
        return isPalindrome;
    }

    
    public Node reverseSecondHalf(Node middle) {
        if (middle == null || middle.next == null) {
            return middle; 
        }
        Node prevNode = middle;
        Node currNode = middle.next;
        while (currNode != null) {
            Node nextNode = currNode.next;
            currNode.next = prevNode; 
            prevNode = currNode; 
            currNode = nextNode; 
        }
        middle.next = null; 
        return prevNode; 
    }

    
    public Node findMiddle() {
        Node slow = head; 
        Node fast = head; 
        while (fast != null && fast.next != null) {
            slow = slow.next; 
            fast = fast.next.next; 
        }
        return slow; 
    }
    public boolean checkCycle(Node head){
        if(head==null){
            System.out.println("EMPTY LIST -> ");
            return false;
        }
        Node slow=head;
        Node fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            
            if(fast==slow){
                
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            LLloop list2 = new LLloop();
            System.out.println("ENTER DATA -> ");
            String data = sc.nextLine();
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

            list2.head = list2.reverseRecursion(list2.head);
            list2.printList();
            list2.printSize();

            
            System.out.println("ENTER NODE NUMBER FROM LAST ->");
            int n = sc.nextInt();
            list2.deleteNodeFromLast(n);
            list2.printList();
            list2.printSize();

            
            System.out.println("PALINDROME -> " + list2.isLlPalindrome());
            list2.printList();
            list2.printSize();
            
            System.out.println("CYCLE IN LL -> "+list2.checkCycle(list2.head));
            list2.printList();
            list2.printSize();
        }
    }
}

