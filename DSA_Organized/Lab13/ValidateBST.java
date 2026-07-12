class Node {
    int data;
    Node left, right;
    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

public class ValidateBST {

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

    // Delete node from BST (same as previous)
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

    // BST Validation
    static boolean isBST(Node root) {
        return isBSTUtil(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    static boolean isBSTUtil(Node root, long min, long max) {
        if (root == null) return true;
        if (root.data <= min || root.data >= max) return false;
        return isBSTUtil(root.left, min, root.data) &&
               isBSTUtil(root.right, root.data, max);
    }

    public static void main(String[] args) {
        Node root = null;
        int[] values = {10, 6, 15, 3, 8, 12, 18};
        for (int v : values) root = insert(root, v);

        System.out.print("Inorder before: ");
        inorder(root);
        System.out.println();
        System.out.println("Is BST? " + isBST(root));

        int[] keysToDelete = {3, 12, 6};
        for (int key : keysToDelete) {
            root = delete(root, key);
            System.out.print("Inorder after deleting " + key + ": ");
            inorder(root);
            System.out.println("\nIs BST? " + isBST(root));
        }
    }
}
