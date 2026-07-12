 class Qno3 {
    public static void main(String[] args) {
       //ip address replace . with [.]

        String a = "13.35.67.86";
        char[] arr = a.toCharArray();
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<arr.length; i++){
           if(arr[i] == '.'){
               sb.append("[.]");
           } else {
               sb.append(arr[i]);
           }
        }
        System.out.println(sb);
       
    }
}
