import java.util.Scanner;
class Qno2 {
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter String : ");
		String name = sc.next();
		
		int sum = 0 ;
		int absl= 0;
		char[] nameChar = name.toCharArray();
	 
		for(int i = 0; i<nameChar.length-1; i++){
			
				absl = (nameChar[i] - nameChar[i+1]);
				if(absl<0){
					absl*=-1;
				}
				sum+=absl;
					
			
		}
		System.out.print("Score of String : "+sum);
	}
}

 