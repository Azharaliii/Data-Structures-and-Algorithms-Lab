import java.util.Scanner;

public class PatientPriority {
    private static final int MAX_SIZE = 50;
    private String[][] arr = new String[MAX_SIZE][2];
    private int size = 0;

    public void enqueue() {
        if (size >= MAX_SIZE) {
            System.out.println("Queue is full!");
            return;
        }

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Patient Name: ");
        arr[size][0] = sc.nextLine();
        System.out.print("Enter Priority (1-10): ");
        arr[size][1] = sc.nextLine();
        size++;
        sortQueue();
    }

    public void dequeue() {
        if (size == 0) {
            System.out.println("No patients in queue!");
            return;
        }

        System.out.println("Patient served: " + arr[0][0]);
        for (int i = 0; i < size - 1; i++) {
            arr[i][0] = arr[i + 1][0];
            arr[i][1] = arr[i + 1][1];
        }
        size--;
    }

    public void display() {
        if (size == 0) {
            System.out.println("No patients waiting.");
            return;
        }

        System.out.println("\nCurrent Queue (Highest priority first):");
        for (int i = 0; i < size; i++) {
            System.out.println(arr[i][0] + " (" + arr[i][1] + ")");
        }
    }

    private void sortQueue() {
        for (int i = 0; i < size - 1; i++) {
            for (int j = 0; j < size - i - 1; j++) {
                int p1 = Integer.parseInt(arr[j][1]);
                int p2 = Integer.parseInt(arr[j + 1][1]);
                if (p1 < p2) {
                    String tempName = arr[j][0];
                    String tempPriority = arr[j][1];
                    arr[j][0] = arr[j + 1][0];
                    arr[j][1] = arr[j + 1][1];
                    arr[j + 1][0] = tempName;
                    arr[j + 1][1] = tempPriority;
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PatientPriority pq = new PatientPriority();

        while (true) {
            System.out.println("\n-----------------------");
            System.out.println("Patient Priority Queue");
            System.out.println("-----------------------");
            System.out.println("1. Enqueue (Add Patient)");
            System.out.println("2. Dequeue (Serve Patient)");
            System.out.println("3. Display Queue");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    pq.enqueue();
                    break;
                case 2:
                    pq.dequeue();
                    break;
                case 3:
                    pq.display();
                    break;
                case 4:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
