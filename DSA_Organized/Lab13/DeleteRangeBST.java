import java.util.ArrayList;

class Node {
    int data;
    Node left, right;
    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

public class DeleteRangeBST {

    // Insert node into BST
    static Node insert(Node root, int key) {
        if (root == null) return new Node(key);
        if (key < root.data) root.left = insert(root.left, key);
        else if (key > root.data) root.right = insert(root.right, key);
        return root;
    }

    // Inorder traversal
    static void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    // Delete node from BST
    static Node minNode(Node root) {
        Node current = root;
        while (current.left != null) current = current.left;
        return current;
    }

    static Node delete(Node root, int key) {
        if (root == null) return null;
        if (key < root.data) root.left = delete(root.left, key);
        else if (key > root.data) root.right = delete(root.right, key);
        else {
            if (root.left == null && root.right == null) return null;
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;
            Node successor = minNode(root.right);
            root.data = successor.data;
            root.right = delete(root.right, successor.data);
        }
        return root;
    }

    // Collect all nodes in range [L, R]
    static void collectRange(Node root, int L, int R, ArrayList<Integer> bucket) {
        if (root == null) return;
        if (root.data >= L) collectRange(root.left, L, R, bucket);
        if (root.data >= L && root.data <= R) bucket.add(root.data);
        if (root.data <= R) collectRange(root.right, L, R, bucket);
    }

    // Delete all nodes in range [L, R]
    static Node deleteRange(Node root, int L, int R) {
        ArrayList<Integer> list = new ArrayList<>();
        collectRange(root, L, R, list);
        for (int val : list) {
            root = delete(root, val);
        }
        return root;
    }

    public static void main(String[] args) {
        Node root = null;
        int[] values = {10, 6, 15, 3, 8, 12, 18};
        for (int v : values) root = insert(root, v);

        System.out.print("Inorder before deleteRange: ");
        inorder(root);
        System.out.println();

        root = deleteRange(root, 5, 12);

        System.out.print("Inorder after deleteRange(5,12): ");
        inorder(root);
        System.out.println();
    }
}
