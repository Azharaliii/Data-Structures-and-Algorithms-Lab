class Stack {
    	int capacity;
		int top;
		int[] arr;
		
	// Constructor
    public Stack(int size) {
		arr=new int[size];
		capacity=size;
		top=-1;
	}

    // Push method
    public void push(int value) {
       arr[++top]= value;	
    }

    // Pop method
    public int pop() {
		if(isEmpty()){
			System.out.print("Stack is Overflow.");
		 return -1;
		}
		int deletedValued = arr[top--];
		return deletedValued ;
    }

    // Utility function to return top element in a stack
    public int peek() {
		return arr[top];
		}

    // Utility function to return the size of the stack
    public int size() {
		return top + 1 ;
		}

    // Utility function to check if the stack is empty or not
    public boolean isEmpty() {
		return top==-1;
    }

    // Utility function to check if the stack is full or not
    public boolean isFull() {
        // Write your code here
		return capacity==arr.length;
    }

    public static void main(String[] args) {
        Stack stack = new Stack(3);
        stack.push(1);
        stack.push(2);

        //stack.pop();
//stack.pop();

        stack.push(3);

        System.out.println("Top element is: " + stack.peek());
        System.out.println("Stack size is " + stack.size());

        //stack.pop();

        if (stack.isEmpty()) {
            System.out.println("Stack is Empty");
        } else {
            System.out.println("Stack is Not Empty");
        }
    }
}
