class Task00B{
	 public void IncreasingOrder(int index, char[] arr){
	
	if(index==arr.length){
	//System.out.print(arr[index]+" ");
	return ;
}
	System.out.print(arr[index]+" ");

	IncreasingOrder(index+1,arr);

	
	System.out.print(arr[index]+" ");
	
 	
}
	

	public static void main(String args[]){
	Task00B t1 = new Task00B();
	char[] arr={'a','b','c','d'};	
	
	t1.IncreasingOrder(0, arr);
	;
		}
	}