class RecurrsionPractise{
	
	public static int Factorial(int n){
		if(n==1 ){
			return 1;
		}
		
		//System.out.print(n+" ");
	return  n*(Factorial(n-1));
	}
	
	public static void main(String args[]){
		RecurrsionPractise m1 = new RecurrsionPractise();
		System.out.print(m1.Factorial(5));
	}
}