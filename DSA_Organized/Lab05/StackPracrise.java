class StackPracrise{
	public static void main(String args[]){
		Methods m1 = new Methods(5);
		String str = "({[a+b]+c}{1)";
    m1.ValidParenthesis(str.toCharArray());
	}
}

	class Methods{
		
	 int top;
	 int capacity;
	 char[] arr;
	 
	 Methods(int size){
		 arr = new char[size];
		 top=-1;
		 capacity=size;
		 
	 }


	
	public void push(char val){
		 if (isFull()) {
            System.out.println("Stack Overflow! Cannot push " + val);
            return;
        }
		
			arr[++top]=val;
			    System.out.println("Push : " + arr[top]);
        
		
	}
	
	   public void pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow! Nothing to pop");
            
        }
		char delVal=arr[top--];
		
        System.out.println( "Pop :"+delVal);
    }
	
	public void top(){
		 
		if(isEmpty()){
			System.out.println(-1);
		 }
		System.out.println("Top "+arr[top]);
	}
	
	
	public boolean isEmpty(){
		return top==-1;
	}
	public boolean isFull(){
		return top==capacity-1;
	}
	public int Size(){
		return top+1;
	}
	//ch = {'[','{','(',']','}'}
	public void ValidParenthesis(char[] ch){
		
		for(int i=0; i<ch.length; i++){
			
				if(ch[i]=='[' || ch[i]=='{' || ch[i]=='('){
					
					push(ch[i]); // push opening brackets
					}
					else if(ch[i]==']' || ch[i]=='}' || ch[i]==')'){
						if(isEmpty()){ 
								System.out.println("Invalid: closing bracket without opening");
								return;
								}
            char topChar = popAndReturn(); // we’ll make a helper for pop
            
			if((ch[i]==']' && topChar!='[') || 
               (ch[i]=='}' && topChar!='{') || 
               (ch[i]==')' && topChar!='(')) {
                System.out.println("Invalid: mismatched brackets");
                return;
            }
        }
    }
    if(isEmpty()){
        System.out.println("Valid Parenthesis");
    } else {
			System.out.println("Invalid: not all brackets closed");
				}
		}

	// helper pop that returns the element
	public char popAndReturn() {
		if(isEmpty()) return '\0';
			return arr[top--];
		}

	
}