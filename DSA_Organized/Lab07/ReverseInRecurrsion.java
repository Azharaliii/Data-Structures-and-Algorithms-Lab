class ReverseInRecurrsion{
	public static void main(String args[]){
		Methods m1 = new Methods();
		m1.insertAtBeg(1);
		m1.insertAtBeg(2);
		m1.insertAtBeg(3);
		m1.insertAtBeg(4);
		
		m1.printList();
		//m1.printList();
		System.out.println();
		m1.printReverse(m1.head);
	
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
	 
	
	
	 // Print reverse using recursion
    public void printReverse(Node node) {
        if (node == null) {
            return;
        }
        printReverse(node.next); // go to end first
        System.out.print(node.data + " -> "); // print while returning
    }

	 
	 }
	 


