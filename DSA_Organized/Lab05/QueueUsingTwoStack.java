

// Queue using two stacks
class QueueUsingTwoStack {
    private MyStack s1, s2;

    // Constructor
    QueueUsingTwoStack(int size) {
        s1 = new MyStack(size);
        s2 = new MyStack(size);
    }

    // Enqueue operation
    public void enqueue(int data) {
        s1.push(data);
    }

    // Dequeue operation
    public int dequeue() {
        if (s2.isEmpty()) {
            while (!s1.isEmpty()) {
                s2.push(s1.pop());
            }
        }

        if (s2.isEmpty()) {
            System.out.println("Queue is empty");
            return -1;
        }

        return s2.pop();
    }

    public static void main(String[] args) {
        QueueUsingTwoStack q = new QueueUsingTwoStack(10);

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        System.out.println(q.dequeue()); // 10
        System.out.println(q.dequeue()); // 20
        System.out.println(q.dequeue()); // 30
        System.out.println(q.dequeue()); // Queue is empty → -1
    }
}
// Custom Stack implementation (array-based)
class MyStack {
    private int[] arr;
    private int top;

    // Constructor
    MyStack(int size) {
        arr = new int[size];
        top = -1;
    }

    // Push operation
    public void push(int val) {
        if (top == arr.length - 1) {
            System.out.println("Stack overflow");
            return;
        }
        arr[++top] = val;
    }

    // Pop operation
    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack underflow");
            return -1;
        }
        return arr[top--];
    }

    // Peek operation
    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack empty");
            return -1;
        }
        return arr[top];
    }

    // Check empty
    public boolean isEmpty() {
        return top == -1;
    }
}
