 class DsaRevise {
	 Node head,tail;
	 public static void main(String args[]){
        DsaRevise m1 = new DsaRevise();
		m1.insertNode(1);
		m1.insertNode(10);
		m1.insertNode(100);
		m1.insertNode(1000);
		m1.insertNode(10000);
		m1.Backward();
		System.out.println(" After Backward ");
		m1.print();
		m1.removeAtPosition(2);
		System.out.println();
		System.out.println(" After Removing the index 2. ");
		m1.print();
		System.out.println();
		m1.removeFromBeg();
		System.out.println("After Remove from Begining.");
		m1.print();
		System.out.println();
		m1.removeFromEnd();
		System.out.println("After Remove from Ending.");
		m1.print();
       }
	 public void insertNode(int data){
            Node newNode = new Node(data);
			 
				if (head == null) {
					head = newNode;
					return;
				}

			 Node temp=head;
             while(temp.next!=null){
				 temp=temp.next;
			}
			 temp.next=newNode;
    } 
	 public void insertAtbegin(int data){
		Node newNode = new Node(data);
		
			 newNode.next=head;
			 head= newNode;
		 } 
	 public void removeFromBeg(){
		 if(head==null){
			 System.out.print(" Nothing to Delete.");
			 
		 }
		 head=head.next;
		 
	 }
	 public void removeFromEnd(){
		 Node temp=head;
		 if(head==null){
			 System.out.print(" Nothing to Delete.");
			}
		 while(temp.next.next!=null){
			 temp=temp.next;
		 }
		 temp.next=null;
	 }
	 public void removeAtPosition(int index){
		 
		 int count=0;
		 Node newNode = new Node(index);
		 Node temp=head;
		 
		 if(head==null){
			 System.out.print("Nothing to Remove. ");
			 return ;
		 }
		 
		 if(index==0){
			 head=head.next;
			 return ;
		 }
		 while(temp != null && count < index - 1){
			 temp=temp.next;
			 count++;
		 }
		 temp.next=temp.next.next;
	 }
	public void removeVal(int val){
		
		Node newNode = new Node(val);
		Node temp = head;
		
		if(val==temp.data){
			temp=temp.next;
			return;
		}
		while(temp.next.data!=val && temp.next!=null){
			temp=temp.next;
			}
			temp.next=temp.next.next;
			
	}
	public void Backward(){
		Node curr = tail;
		
		while(curr!=null){
			System.out.print(curr.data+" ");
			curr=curr.pre;
		}
	}
     public void print(){
		Node temp=head;
		while(temp!=null){
			System.out.print(temp.data+"->");
			temp=temp.next;
		}
		System.out.print(" Null");
	}
}
class Node{
	

    int data;
    Node next;
	Node pre;
    
    Node(int data){
        this.data=data;
        this.next=null;
		this.pre=pre;
    }
    
    
	
}
