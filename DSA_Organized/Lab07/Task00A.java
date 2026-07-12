class Task00A{
 public void Dscending(int n){
	
       if(n==0)
	return ;
	
  System.out.print(n+" ");
	Dscending(n-1);
	}

 public void Ascending(int n){
	if(n==1){ //base case 
	System.out.print(n+" ")	;
	return ;
	}
	Ascending(n-1);
	System.out.print(n+" ");
	

}




	public static void main(String args[]){
       Task00 t1 = new Task00();
	System.out.println(" Descending Order : ");
	t1.Dscending(5);
	System.out.println();
	System.out.println(" Assending Order : ");
	t1.Ascending(5);
    }
}