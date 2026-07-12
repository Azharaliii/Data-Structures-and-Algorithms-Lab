public class StrStr {
    public static void main(String args[]){
        String haystack = "helloWorld";
        String needle = "World";

        int n = haystack.length();
        int m = needle.length();
        int i = 0, j = 0;

            if(m > n) {
             System.out.println("-1");
            }
        for(i = 0; i <= n - m; i++) {
            for(j = 0; j < m; j++) {
                if(haystack.charAt(i + j) != needle.charAt(j)) {
                    break;
                }
            }
            if(j == m) {
                System.out.println("Needle found at index: " + i);
                return;
            }

        }

    }
}
