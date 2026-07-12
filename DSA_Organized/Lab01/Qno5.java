import java.util.ArrayList;
import java.util.List;

public class Qno5 {
    
    public List<Integer> findWordsContaining(String[] words, char x) {
        List<Integer> result = new ArrayList<>();
        
        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            
            for (int j = 0; j < word.length(); j++) {
                if (word.charAt(j) == x) {
                    result.add(i);
                    break; // ek baar mil gaya to aage check ki zaroorat nahi
                }
            }
        }
        
        return result;
    }
    public static void main(String[] args) {
        Qno5 obj = new Qno5();
        String[] words = {"apple", "banana", "cherry", "date"};
        char x = 'a';
        List<Integer> indices = obj.findWordsContaining(words, x);
        System.out.println("Indices of words containing '" + x + "': " + indices);
    }
}
