class StackPractise{
	public static void main(String args[]){
		Methods m1 = new Methods(4);
		m1.push(1);
		m1.push(2);
		m1.push(3);
		m1.push(4);
		System.out.println("Total number of elements in Stack : "+ m1.getSize());
        m1.peek();
		System.out.println();
		m1.pop();
		System.out.println();
		if(m1.isEmpty()){
			System.out.print("Stack is Empty...");
		}else{
			System.out.print("Stack is not Empty..");
		}
		m1.peek();
	}
}
 class Methods{
	 int capacity;
	 int[] arr;
	 int top;
	 
	 Methods(int size){
		 arr= new int[size];
		 capacity=size;
		 top=-1;
		 
	 }
 

	public boolean isEmpty(){
		return top==-1;
	}
	public boolean isFull(){
		return top == capacity-1;
	}
	public int getSize(){
		return top+1;
	}
	
	public void push(int value){
		if(isFull()){
			System.out.print("Stack is OverFlow[ :(  ]");
		return ;
		}
		arr[++top]=value;
	}
  
    public void pop(){
		if(isEmpty()){
			System.out.println(" Stack is empty... :) ");
		 
		}else {
			int deletedVal = arr[top];
			top--;
			System.out.println("Deleted Valued : "+ deletedVal);
		}
	}
	
	public void peek(){
		System.out.println("Top Element : "+arr[top]);
	}
 }
  
  
  