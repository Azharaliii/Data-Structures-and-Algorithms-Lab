public class LinkedListCycleCheck {
	
	 public static void main(String[] args) {
        ListNode node1 = new ListNode(3);
        ListNode node2 = new ListNode(2);
        ListNode node3 = new ListNode(0);
        ListNode node4 = new ListNode(-4);

        // Linking nodes: 3 -> 2 -> 0 -> -4
        node1.next = node2;
        node2.next = node3;
        node3.next = node4;

        // Uncomment below line to create a cycle (-4 -> node2)
        node4.next = node2; 

        // Checking for cycle
        if (hasCycle(node1)) {
            System.out.println("Cycle detected in Linked List.");
        } else {
            System.out.println("No cycle in Linked List.");
        }
    }

    // Function to check cycle using Floyd's Algorithm
    public static boolean hasCycle(ListNode head) {
        if (head == null || head.next == null) {
            return false; 
        }

        ListNode slow = head; // moves 1 step
        ListNode fast = head; // moves 2 steps

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                return true; // Cycle detected
            }
        }
        return false; // No cycle
    }

    
}

class ListNode {
    int val;        
    ListNode next;  

    
    ListNode(int x) {
        val = x;
        next = null;
    }
}

