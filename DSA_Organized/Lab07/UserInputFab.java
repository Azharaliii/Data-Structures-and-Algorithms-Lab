import java.util.Scanner;
class UserInputFab{
	
	public  void fabonaci(int a,int b, int n){
		if(n==0){
			return ;
		}
		System.out.print(a+" ");
		
		fabonaci(b , a+b ,n-1);
	}
	
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter n numbers for Generating fabonaci Series: ");
		int n=sc.nextInt();
		UserInputFab m1 = new UserInputFab();
		
		m1.fabonaci(0,1,n);
	}
}