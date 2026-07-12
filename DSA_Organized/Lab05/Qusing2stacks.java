class Qusing2stacks{
 int top1;
 int top2;
 int capacity;
 int[] stack1;
 int[] stack2;
 
	Qusing2stacks(int size){
		capacity=size;
		stack1= new int [capacity];
		stack2= new int [capacity];
		top1=-1;
		top2=-1;
		
	}
	
	boolean isEmpty(){
		return top1==-1 && top2==-1;
	}
	
	void push(int value){
		if(isEmpty()){
			stack1[++top1]=value;
		}
	}
	
	public int pop(){
		if(isEmpty()){
			return -1;
		}
		if(top2==-1){
			while(top1>=0){
				stack1[--top1]=stack2[top2++];
			}
		}
		return stack2[top2--];
	}
	
	public int peek(){
		if(!top2==-1){
			while(top2>=0){
				stack1[--top1]=stack2[top2++];
			}
		}
		return stack2[top2];
	}
	
 }