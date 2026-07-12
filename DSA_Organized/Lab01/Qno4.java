 class Qno4 {
    public static void main(String[] args) {
        // jewls and stones
        String jewels = "aA";
        String stones = "aAAbbbb";
        int count = 0;
        char[] jt = jewels.toCharArray();
        char[] st = stones.toCharArray();
        for (int i=0 ; i<jt.length; i++){
            for (int j=0; j<st.length; j++){
                if (st[i] == jt[j]){
                    count++;
                   }
            }
        }
        System.out.println(count);
    }
  }

