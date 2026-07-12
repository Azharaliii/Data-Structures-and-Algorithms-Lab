class Stack{
  public static void main(String args[]){
	  StackPractise s1 = new StackPractise(4);
	  s1.push(1);
	  s1.push(2);
	  s1.push(3);
	  s1.push(4);
	  s1.display();
  }
}
class StackPractise{
	int[] arr;
	int top;
	int MaxSize; // default capacity of array
	
	//constructor
	
	StackPractise(int size){
		arr=new int[size];
		MaxSize = size;
		top= - 1;
	}
	
	
	public int getSize() {
		return top+1;
	}
	
	public  isFull(){
			return size=capacity;
		
	}
	
	public isEmpty(){
		top=-1;
		return true;
	}
	
	//Push method
	public void push(int value){
		if(!isFull) {
			value=arr[++top];
			System.out.println("Inserted "+value+" in StackArray.");
		}
		else {
			System.out.print("Stack is full "+value+"  Cannot inserted in the Stack.");
		}
	}

	public void pop(){
		if(!isEmpty){
			int deletedValued;
			arr[top--]=deletedValued;		
			System.out.print(value+" has been Removed from the Stack.");
			return value ;
		}
		else{
		   System.out.print(" Stack is full... ");
		}
	}
	
    public void peak(){
	  return arr[top];
	}
	
	public void display(){
		for(int i=0;i<capacity; i++){
			System.out.print(arr[i]+" ");
		}
	}
}