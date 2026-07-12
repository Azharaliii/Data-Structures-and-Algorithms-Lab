class LList{
	public static void main(String args[]){
		Methods m1 = new Methods();
		m1.insertAtBeg(1);
		m1.insertAtBeg(2);
		m1.insertAtBeg(3);
		m1.insertAtBeg(4);
		
		m1.printList();
	
	}
}



class Node {
	int data;
	Node next;
	
	Node(int data){
		this.data=data;
		this.next=null;
	}
	
}

class Methods{
	Node head;
  	void insertAtBeg(int data){
	  Node newNode = new Node(data);
		if(head==null){
			head = newNode;
			return;
		}
		newNode.next=head;
		head=newNode;
		
	}
	 void printList(){
		Node curr = head;
		while(curr!=null){
			System.out.print(curr.data+" ");
			curr=curr.next;
		
		}	
}
}

