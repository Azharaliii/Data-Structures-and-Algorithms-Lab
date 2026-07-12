class StackPracrise{
	public static void main(String args[]){
		Methods m = new Methods();
		m1.push(1);
		m1.push(2);
		m1.push(3);
		m1.push(4);
		m1.push(5);
		
		
	}
}

	class Methods{
		
	 int size;
	 int capacity;
	 int[] arr;
	 
	 Methods(int size){
		 this.size=-1;
		 capacity=size;
		 arr=new arr[capacity];
	 }


	
	public void push(int val){
		if(isEmpty()){
			arr[size]=val;
			size++;
		}
	}
	
	public void pop(){
		if(isFull()){
			arr[size]=-1;
			size--;
		}
	}
	
	public int top(){
		 if(!isEmpty()){
			 int delteVal=arr[size--];
			 return delteVal;
		 }
	}
	
	
	public int isEmpty(){
		return size==-1;
	}
	public int isFull(){
		return size==capacity;
	}
	public int Size(){
		return size==+1;
	}
	
	
}