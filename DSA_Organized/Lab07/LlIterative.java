class LlIterative{
	public static void main(String args[]){
		Methods m1 = new Methods();
		m1.insertAtBeg(1);
		m1.insertAtBeg(2);
		m1.insertAtBeg(3);
		m1.insertAtBeg(4);
		
		m1.printList(m1.head);
	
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
	static void printList(Node curr){
		if(curr == null){
			return;
		}
		System.out.print(curr.data+" -> ");
		printList(curr.next);
		
		}	
}

