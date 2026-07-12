import java.util.Scanner;

class FindTarRecurr{
	public static void main(String args[]){
		Method mm = new Method();
		Scanner sc = new Scanner(System.in);
		int[] arr={0,1,2,3,4,5,6,7,8,9};
		int target=sc.nextInt();
		//int i=0;
		System.out.print(mm.findtarget(arr,target,0));
	}
}
class Method{
		
				public int findtarget(int arr[],int target,int i){
		
					if(i==arr.length){
						return 0;			  
						}
		 
							if (target==arr[i]) {
								return 1;
							}
			
		 return  findtarget(arr,target, i+1);
		     
		}
}
