
public class LinkedListTest {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();

        // Add elements
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        // Loop method timing
        long startLoop = System.nanoTime();
        System.out.print("Loop print: ");
        list.printLoop();
        long endLoop = System.nanoTime();
        System.out.println("Loop time (ns): " + (endLoop - startLoop));

        // Recursion method timing
        long startRec = System.nanoTime();
        System.out.print("Recursion print: ");
        list.printRecursion(list.head);
        long endRec = System.nanoTime();
        System.out.println("Recursion time (ns): " + (endRec - startRec));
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

class LinkedList {
    Node head;

    // Add node at end
    void add(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
    }

    // Print linked list using loop
    void printLoop() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    // Print linked list using recursion
    void printRecursion(Node node) {
        if (node == null) {
            System.out.println();
            return;
        }
        System.out.print(node.data + " ");
        printRecursion(node.next);
    }
}
