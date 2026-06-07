class ListNode {
    ListNode next;

    ListNode() {        
        this.next = null;
    }
}

public class Removecyclell {

     boolean removeCycle(ListNode head) {
        if (head == null) return false;

        ListNode slow = head;
        ListNode fast = head;

        
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            
            if (slow == fast) {
                
                slow = head;
                while (slow != fast) {
                    slow = slow.next;
                    fast = fast.next;
                }

                
                ListNode current = slow;
                while (current.next != slow) {
                    current = current.next;
                }
                current.next = null; 
                return true; 
            }
        }
        return false; 
    }

     static void printList(ListNode head, int maxNodes) {
        ListNode current = head;
        int count = 0; 
        while (current != null && count < maxNodes) {
            System.out.print("Node -> ");
            current = current.next;
            count++;
        }
        if (count >= maxNodes) {
            System.out.println("... (potential infinite loop detected)");
        } else {
            System.out.println("null");
        }
    }

    public static void main(String[] args) {
        
        ListNode head = new ListNode();
        head.next = new ListNode();
        head.next.next = new ListNode();
        head.next.next.next = head.next; 

        Removecyclell remover = new Removecyclell();
        boolean cycleRemoved = remover.removeCycle(head);
        System.out.println("Cycle removed: " + cycleRemoved); 

        
        System.out.println("Linked list after removing cycle:");
        printList(head, 10); 
    }
}
