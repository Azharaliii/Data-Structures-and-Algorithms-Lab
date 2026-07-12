class QueueLinkedList {
    public static void main(String args[]) {
        Queue q = new Queue();
        
        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        q.enqueue(4);

        System.out.println("Front element is: " + q.peek());

        q.dequeue();   
        q.dequeue();   
        q.dequeue();   
        q.dequeue();   

        if (q.isEmpty()) {   
            System.out.println("Queue is empty");   
        } else {   
            System.out.println("Queue is not empty");   
        }   
    }   
}

// A linked list node
class Node {
    int data;
    Node next;
    
    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}

// Queue using linked list
class Queue {
    private Node front = null, rear = null;

    // Insert at the end
    public void enqueue(int item) {
        Node newNode = new Node(item);

        if (rear == null) {  // empty queue
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }

        System.out.println(item + " enqueued.");
    }

    // Remove from front
    public int dequeue() {
        if (front == null) {
            System.out.println("Queue is empty. Cannot dequeue.");
            return -1;
        }

        int delVal = front.data;
        front = front.next;

        if (front == null) rear = null; // queue became empty

        System.out.println("Deleted value: " + delVal);
        return delVal;
    }

    // Get front element
    public int peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty. No front element.");
            return -1;
        }
        return front.data;
    }

    // Check if queue is empty
    public boolean isEmpty() {
        return front == null;
    }
}
