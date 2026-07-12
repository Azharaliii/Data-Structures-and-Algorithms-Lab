class CircularStackInArrays{
	public static void main(String args[]){
		Methods m1 = new  Methods(5);
		   // Enqueue operations
        m1.enqueue(1);
        m1.enqueue(2);
        m1.enqueue(3);
        m1.enqueue(4);
        m1.enqueue(5);

        // Dequeue one element
        m1.dequeue();

        // Peek current front
        m1.peek();

        // Size of queue
        System.out.println("Current Size: " + m1.getSize());

        // Enqueue to test wrap-around
        m1.enqueue(6);

        // Print final state
        m1.printQueue();
		}	
	}
class Methods{
	
	private int front;
	private int rear;
	private int[] arr;
	private int capacity;
	private int count;
	
	Methods(int size){
		arr = new int[size];
		front =0;
		capacity=size;
		rear=-1;
		count=0;

	}
	
	 public int getSize(){
		return count;
	 }
		
	 public boolean isEmpty(){
		 return (count==0);
	 } 
	 

	 public boolean isFull(){
		return (count==capacity); 
	 }
	 
	 public void enqueue(int item){
		 if(isFull()){
			System.out.println("Q is full.");
			}
			else{
			  rear=(rear +1 )%capacity;
			  arr[rear]=item;
			   count++;
			   System.out.println(item+" inserted.");
			}
	 }
	  public void dequeue(){
		if(isEmpty()){
			System.out.println("Q is empty can't delete anu value. ");
		}
		else{
		  int delVal = arr[front];
		  front = (front+1)%capacity;
		  count--;
		  System.out.println("Dequeue : "+delVal);
		 }
	  }
	 
	  public void peek(){
	    System.out.println("Peek "+ arr[front]);	 
	  }
	  
	  public void printQueue() {
        System.out.print("Queue state: ");
        for (int i = 0; i < count; i++) {
            int index = (front + i) % capacity;
            System.out.print(arr[index] + " ");
        }
        System.out.println();
    }
	 
	}
	

	