import java.util.Scanner;
class FindTarget{
	
	public static void main(String args[]){
		FindTarget ft = new FindTarget();
		Scanner sc = new Scanner(System.in);
		int[] arr={1,2,3,4,5,6,7,8,9};
		int target=sc.nextInt();
		System.out.print(ft.findtarget(target));
		
	public int findtarget(arr[]){
		for(int i=0; i<arr.length; i++){
			if(target==arr[i]){
				return 1;
				break;
		}
		return 0;
	}
	}
}