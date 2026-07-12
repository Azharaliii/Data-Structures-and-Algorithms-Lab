import java.util.ArrayList;

public class TopKMaxHeap {

    static class MaxHeap {
        ArrayList<Integer> h = new ArrayList<>();

        void insert(int x) {
            h.add(x);
            heapifyUp(h.size() - 1);
        }

        Integer extractMax() {
            if (h.isEmpty()) return null;
            int max = h.get(0);
            int last = h.remove(h.size() - 1);
            if (!h.isEmpty()) {
                h.set(0, last);
                heapifyDown(0);
            }
            return max;
        }

        void heapifyUp(int i) {
            while (i > 0) {
                int parent = (i - 1) / 2;
                if (h.get(i) > h.get(parent)) {
                    int temp = h.get(i);
                    h.set(i, h.get(parent));
                    h.set(parent, temp);
                    i = parent;
                } else break;
            }
        }

        void heapifyDown(int i) {
            int size = h.size();
            while (i < size) {
                int left = 2 * i + 1;
                int right = 2 * i + 2;
                int largest = i;

                if (left < size && h.get(left) > h.get(largest)) largest = left;
                if (right < size && h.get(right) > h.get(largest)) largest = right;

                if (largest != i) {
                    int temp = h.get(i);
                    h.set(i, h.get(largest));
                    h.set(largest, temp);
                    i = largest;
                } else break;
            }
        }
    }

    // Extract k largest elements from array
    static int[] topK(int[] a, int k) {
        MaxHeap mh = new MaxHeap();
        for (int val : a) mh.insert(val);  // Insert all elements

        int limit = Math.min(k, a.length);
        int[] result = new int[limit];
        for (int i = 0; i < limit; i++) {
            result[i] = mh.extractMax();    // Extract max k times
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = {6, 1, 9, 2, 10, 3};
        int[] ans = topK(arr, 3);

        System.out.print("Top 3 largest elements: ");
        for (int v : ans) System.out.print(v + " ");
        System.out.println();
    }
}
