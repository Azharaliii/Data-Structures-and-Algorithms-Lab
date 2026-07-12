class QeueuInStackMain {
    public static void main(String args[]) {
        Qusing2stacks q = new Qusing2stacks(5);
        q.push(1);
        q.push(2);
        q.push(3);
        q.push(4);
        q.push(5);

        System.out.println(q.pop());  // 1
        System.out.println(q.pop());  // 2
        System.out.println(q.peek()); // 3
    }
}

class Qusing2stacks {
    int top1;
    int top2;
    int capacity;
    int[] stack1;
    int[] stack2;

    Qusing2stacks(int size) {
        capacity = size;
        stack1 = new int[capacity];
        stack2 = new int[capacity];
        top1 = -1;
        top2 = -1;
    }

    boolean isEmpty() {
        return top1 == -1 && top2 == -1;
    }

    void push(int value) {
        if (top1 == capacity - 1) {
            System.out.println("Queue overflow");
            return;
        }
        stack1[++top1] = value;
    }

    public int pop() {
        if (isEmpty()) {
            System.out.println("Queue underflow");
            return -1;
        }
        if (top2 == -1) { // move elements only if stack2 is empty
            while (top1 >= 0) {
                stack2[++top2] = stack1[top1--];
            }
        }
        return stack2[top2--];
    }

    public int peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return -1;
        }
        if (top2 == -1) {
            while (top1 >= 0) {
                stack2[++top2] = stack1[top1--];
            }
        }
        return stack2[top2]; // don't pop, just look
    }
}
