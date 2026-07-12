class BinToDeci {
    public static void main(String args[]) {
        Ll n = new Ll();
        n.insert(0);
        n.insert(1);
        n.insert(0);
		n.insert(1);
		n.insert(1);

        System.out.print("[");
        n.printlist();
        System.out.println("]");

        int decimal = n.BinaryConverter();
        System.out.println("Decimal value: " + decimal);
    }
}

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class Ll {
    Node head;

    void insert(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }

    int BinaryConverter() {
        int sum = 0;
        Node temp = head;

        while (temp!=null) {
            sum = sum * 2 + temp.data; // shift left, add bit
            temp = temp.next;
        }
        return sum;
    }

    void printlist() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data);
            if (temp.next != null) System.out.print(".");
            temp = temp.next;
        }
    }
}
