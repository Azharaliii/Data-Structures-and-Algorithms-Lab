class TimeInFabonacii {
    public static void main(String args[]) {
        TimeInFabonacii m1 = new TimeInFabonacii();
        
		//LOOP 
		long StartLoop=System.nanoTime();
		System.out.print("Fabonacii Series using Loop. ");
		m1.LoopInFabonacii(0,1,15);
		long EndLoop=System.nanoTime();
		System.out.println("\nTime (Loop): " + (EndLoop - StartLoop) + " ns");
		
		//Recurssion
		long StartLoop2=System.nanoTime();
		System.out.print("Fabonacii Series using Recurssion. ");
		m1.FabSeries(0,1,15);
		long EndLoop2=System.nanoTime();
		System.out.println("\nTime (Loop): " + (EndLoop2 - StartLoop2) + " ns");
		
    }

	
	
	public void FabSeries(int a, int b, int n){
		
		if(n==0){
				return ;
		}
		System.out.print(a+" ");
		
		
			FabSeries(b,a+b,n-1);
	}


    public void LoopInFabonacii(int a, int b,int n) {
        
        System.out.print(a + " " + b + " ");
        
        for(int i = 2; i < n; i++) {
            int temp = a + b;
            System.out.print(temp + " ");
            a = b;
            b = temp;
        }
    }
}
