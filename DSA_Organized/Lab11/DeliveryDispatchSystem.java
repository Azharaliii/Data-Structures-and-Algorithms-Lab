import java.util.Scanner;

public class DeliveryDispatchSystem {

    static class Delivery {
        String id;
        int priority;

        Delivery(String id, int priority) {
            this.id = id;
            this.priority = priority;
        }
    }

    static class PriorityQueue {
        Delivery[] queue;
        int size;

        PriorityQueue(int capacity) {
            queue = new Delivery[capacity];
            size = 0;
        }

        // Add Delivery in priority order (higher = more urgent)
        void addDelivery(String id, int priority) {
            Delivery newDelivery = new Delivery(id, priority);
            int i;
            for (i = size - 1; i >= 0 && queue[i].priority < priority; i--) {
                queue[i + 1] = queue[i];
            }
            queue[i + 1] = newDelivery;
            size++;
        }

        // Remove the highest priority delivery
        void dispatchDelivery() {
            if (size == 0) {
                System.out.println("No deliveries to dispatch.");
                return;
            }
            System.out.println("Delivery " + queue[0].id + " dispatched.");
            for (int i = 1; i < size; i++) {
                queue[i - 1] = queue[i];
            }
            size--;
        }

        // Peek at the next delivery
        void peekNext() {
            if (size == 0) {
                System.out.println("No deliveries in queue.");
                return;
            }
            System.out.println("Next Delivery: " + queue[0].id);
        }

        // Display all deliveries
        void displayQueue() {
            if (size == 0) {
                System.out.println("Queue is empty.");
                return;
            }
            System.out.print("Current Queue: ");
            for (int i = 0; i < size; i++) {
                System.out.print(queue[i].id + "(" + queue[i].priority + ")");
                if (i < size - 1) System.out.print(" ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PriorityQueue pq = new PriorityQueue(50);
        int choice;

        do {
            System.out.println("\n1. Add Delivery");
            System.out.println("2. Dispatch Delivery");
            System.out.println("3. Peek Next Delivery");
            System.out.println("4. Display Queue");
            System.out.println("5. Exit");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Delivery ID and Priority: ");
                    String id = sc.next();
                    int priority = sc.nextInt();
                    pq.addDelivery(id, priority);
                    break;

                case 2:
                    pq.dispatchDelivery();
                    break;

                case 3:
                    pq.peekNext();
                    break;

                case 4:
                    pq.displayQueue();
                    break;

                case 5:
                    System.out.println("Exiting program.");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 5);

        sc.close();
    }
}
