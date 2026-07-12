import java.util.ArrayList;

public class MaxHeapTask {

    static class MaxHeap {
        ArrayList<Integer> h = new ArrayList<>();

        // Insert a value into heap
        void insert(int x) {
            h.add(x);                  // Add at the end
            heapifyUp(h.size() - 1);   // Restore max-heap property
        }

        // Return the max element without removing it
        Integer peekMax() {
            if (h.isEmpty()) return null;
            return h.get(0);
        }

        // Remove and return the max element
        Integer extractMax() {
            if (h.isEmpty()) return null;
            int max = h.get(0);
            int last = h.remove(h.size() - 1);
            if (!h.isEmpty()) {
                h.set(0, last);
                heapifyDown(0);       // Restore heap
            }
            return max;
        }

        // Move element at index i up to restore heap property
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

        // Move element at index i down to restore heap property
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

    public static void main(String[] args) {
        MaxHeap mh = new MaxHeap();
        int[] values = {10, 4, 9, 1, 7, 5, 3};

        System.out.println("Inserting values:");
        for (int v : values) {
            mh.insert(v);
            System.out.println("Inserted " + v + ", max now: " + mh.peekMax());
        }

        System.out.println("\nExtracting max repeatedly:");
        while (mh.peekMax() != null) {
            System.out.println(mh.extractMax());
        }
    }
}
