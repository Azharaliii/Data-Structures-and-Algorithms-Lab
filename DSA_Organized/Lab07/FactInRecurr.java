import java.util.Scanner;
class FactInRecurr{
	
	public static int factorial(int n){
	  if(n<=1){
		  return n;
	  }
		return factorial(n-1) * n ;
	
}
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number: ");
		int a = sc.nextInt();
		System.out.print(factorial(a));
	}
}