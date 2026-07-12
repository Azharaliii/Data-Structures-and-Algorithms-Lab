
// Main function
class QueueInArrays {
    public static void main(String[] args) {
        // create a queue of capacity 5
        Queue q = new Queue(5);

        q.enqueue(1);
        q.enqueue(2);
		q.enqueue(3);
		q.enqueue(4);
		q.enqueue(5);
        q.dequeue();
        q.peek();
        System.out.println("Queue size is " + q.size());
        q.dequeue();
        q.dequeue();
		q.peek();
		q.dequeue();
		q.peek();
		q.dequeue();
		q.peek();
		System.out.println("Queue size is " + q.size());
        
		
        if (q.isEmpty())
            System.out.println("Queue Is Empty");
        else
            System.out.println("Queue Is Not Empty");
    }
}

// Class for queue
class Queue {

    private int arr[];
    private int capacity;
    private int count;
    private int front;
    private int rear;

    // Constructor to initialize queue
    Queue(int size) {
        arr = new int[size];
        capacity = size;
        front = 0;
        rear = -1;
        count = 0;
    }


    public void enqueue(int item) {
		if(isFull()){
			System.out.print(" Queue is Full. ");
		}else{
			++rear;
			arr[rear]=item;
			count++;
			System.out.println(item + " added to queue");
		}
    }
	
    public void dequeue() {
		if(isEmpty()){
			System.out.println("Can't Apply dequeue operation , due to Queue underflow. ");
		}else{
		int delVal = arr[front];
		front++;
		count--;
		System.out.println("Deleted valued On front : "+delVal);
		}
    }
	
    public void peek() {
		if(isEmpty()){
			System.out.println("Queue is Empty. Can't apply peek .");
		}else{
		    System.out.println("Front / Peek Value: "+arr[front]);
    
		}
	}

    public int size() {
        return count; 
    }

    // Utility function to check if the queue is empty or not
    public boolean isEmpty() {
        return  (count == 0); // temporary return
    }

    // Utility function to check if the queue is full or not
    public boolean isFull() {
        // Write your code here
        return (count==capacity); // temporary return
    }
}
