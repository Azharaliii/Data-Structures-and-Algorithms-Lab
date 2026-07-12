
// Main class to test StackLL
public class StackLinkedList {
    public static void main(String[] args) {
        StackLL stack = new StackLL();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        stack.display();   // 30 -> 20 -> 10 -> NULL
        stack.peek();      // Top element is 30

        stack.pop();       // Popped 30
        stack.display();   // 20 -> 10 -> NULL
    }
}


// Node class for Linked List
class Node {
    int data;       // data part
    Node next;      // pointer to next node

    // Constructor
    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}

// Stack using LinkedList
class StackLL {
    private Node top;   // top pointer (head of stack)

    // Constructor
    public StackLL() {
        this.top = null;
    }

    // Check if stack is empty
    public boolean isEmpty() {
        return top == null;
    }

    // Push operation (insert at beginning)
    public void push(int value) {
        Node newNode = new Node(value);
        newNode.next = top;  // link new node to old top
        top = newNode;       // update top
        System.out.println("Pushed: " + value);
    }

    // Pop operation (remove from beginning)
    public void pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty... :)");
        } else {
            int deletedVal = top.data;
            top = top.next;   // move top pointer to next node
            System.out.println("Popped: " + deletedVal);
        }
    }

    // Peek operation (see top value)
    public void peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty... :)");
        } else {
            System.out.println("Top element is: " + top.data);
        }
    }

    // Display all elements in stack
    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty... :)");
            return;
        }
        Node temp = top;
        System.out.print("Stack elements: ");
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }
}
