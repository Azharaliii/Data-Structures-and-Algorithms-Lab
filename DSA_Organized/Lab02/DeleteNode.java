class DeleteNode {
    public static void main(String args[]) {
        Methods l1 = new Methods();
        l1.insertAt(1);
        l1.insertAt(2);
        l1.insertAt(3);
        l1.insertAt(4);

        System.out.println("Initial Linked List:");
        l1.display();

        System.out.println("\nDeleting node at position 2...");
        l1.DelAtPos(2);
        l1.display();

        System.out.println("\nDeleting First Node...");
        l1.DelFirstNode();
        l1.display();

        System.out.println("\nDeleting Last Node...");
        l1.deleteLastNode();
        l1.display();
    }
}

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class Methods {
    Node head;

    // Delete node at given position
    void DelAtPos(int position) {
        if (head == null) {
            System.out.println("List is empty, nothing to delete.");
            return;
        }

        Node temp = head;
        for (int i = 1; temp != null && i < position - 1; i++) {
            temp = temp.next;
        }

        if (temp == null || temp.next == null) {
            System.out.println("Position out of range.");
            return;
        }

        // Skip the node at 'position'
        temp.next = temp.next.next;
    }

    // Delete first node
    void DelFirstNode() {
        if (head == null) {
            System.out.println("List is empty, nothing to delete.");
            return;
        }
        head = head.next;
    }

    // Delete last node
    void deleteLastNode() {
        if (head == null) {
            System.out.println("List is empty, nothing to delete.");
            return;
        }
        if (head.next == null) { // agar sirf 1 node ho
            head = null;
            return;
        }

        Node cur = head;
        while (cur.next.next != null) {
            cur = cur.next;
        }
        cur.next = null;
    }

    // Insert at beginning
    void insertAt(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    //  Display the linked list
    void display() {
        Node temp = head;
        if (temp == null) {
            System.out.println("List is empty.");
            return;
        }
        while (temp != null) {
            System.out.print(temp.data);
            if (temp.next != null) System.out.print(" -> ");
            temp = temp.next;
        }
        System.out.println();
    }
}
