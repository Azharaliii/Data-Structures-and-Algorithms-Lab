class StackLinkedPractise{
	public static void main(String args[]){
	StackLP l1 = new StackLP();
	l1.push(21);
	//l1.push(22);
	//l1.push(23);

	l1.pop();
	l1.peek();
	
		}
}
class Node{
	int data;
	Node next;
	
	Node(int data){
		this.data=data;
		this.next=null;
	}
}
class StackLP{
	private Node top;
	public boolean isEmpty(){
		return top==null;
	}
	
	
	public void push(int value){
		Node newNode = new Node(value);
			newNode.next=top;
			top=newNode;
			System.out.println(value+ " : Inserted");
	}
	public void pop(){
		
		if(isEmpty()){
			System.out.print("Stack is Empty.");
		}else{
		  int delVal= top.data;
		  top=top.next;
		  System.out.println("Poped Value: "+delVal);
			}
	}
	public void peek(){
		if (top == null) {
				System.out.println("Stack is empty");
		} else {
				System.out.println("Peek: " + top.data);
				}

    }    
	
}
