class Node {
    int data;
    Node next;
    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class MyLinkedList {
    Node head;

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

    void print() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
}
public class TimeInFibonacci {

    // Recursive Helper
    void recursiveFib(int a, int b, int n, MyLinkedList list) {
        if (n == 0) return;
        list.add(a);
        recursiveFib(b, a + b, n - 1, list);
    }

    // Ek hi method for loop + recursion timing
    void calculateFibonacci(int a, int b, int n) {
        // Loop Fibonacci
        MyLinkedList loopList = new MyLinkedList();
        long start1 = System.nanoTime();
        loopList.add(a);
        loopList.add(b);
        for (int i = 2; i < n; i++) {
            int temp = a + b;
            loopList.add(temp);
            a = b;
            b = temp;
        }
        long end1 = System.nanoTime();

        System.out.print("Loop Fibonacci: ");
        loopList.print();
        System.out.println("Loop Time: " + (end1 - start1) + " ns");

        // Recursion Fibonacci
        MyLinkedList recList = new MyLinkedList();
        long start2 = System.nanoTime();
        recursiveFib(0, 1, n, recList);
        long end2 = System.nanoTime();

        System.out.print("Recursion Fibonacci: ");
        recList.print();
        System.out.println("Recursion Time: " + (end2 - start2) + " ns");
    }

    public static void main(String[] args) {
        TimeInFibonacci obj = new TimeInFibonacci();
        obj.calculateFibonacci(0, 1, 10);
    }
}
