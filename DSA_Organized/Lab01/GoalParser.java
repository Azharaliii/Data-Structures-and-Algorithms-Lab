class GoalParser{
	public static void main(String args[]){
		String command = "G()()()()lll";
    StringBuilder sb = new StringBuilder();
		char ch[] = command.toCharArray();
	
	for(int i=0; i<ch.length; i++){
		
	if(ch[i] >= 'A' && ch[i] <= 'Z' || ch[i] >= 'a' && ch[i] <= 'z'){
		sb.append(ch[i]);
		}
	else if (ch[i] =='(' && ch[i+1]==')'){
		ch[i]='o';
		sb.append(ch[i]);
		}
	}
   System.out.print(sb);
	
   }
}
	

	/*
	String command = "G()(al)";
    char[] cArr = command.toCharArray();
    char[] cr = new char[command.length()];
    for(int i=0; i<cArr.length; i++){
       
            if(cArr[i] >= 'A' && cArr[i] <= 'Z' || cArr[i] >= 'a' && cArr[i] <= 'z') {
                cr[i]=cArr[i];
        }else if (cArr[i] == '(' && cArr[i+1]== ')'){
                cr[i] = 'o';
        }
      }
	  for(int i = 0; i <cr.length; i++){
		  System.out.print(cr[i].append());
	  }
	*/
	
	
	