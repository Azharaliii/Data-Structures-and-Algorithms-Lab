class Node {
    int data;
    Node left, right;
    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

public class BSTDelete {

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

    // Find minimum node in a BST (for two children case)
    static Node minNode(Node root) {
        Node current = root;
        while (current.left != null) {
            current = current.left;
        }
        return current;
    }

    // Delete node from BST
    static Node delete(Node root, int key) {
        if (root == null) return null;

        if (key < root.data) {
            root.left = delete(root.left, key);
        } else if (key > root.data) {
            root.right = delete(root.right, key);
        } else {
            // Node found
            // Case 1: No child
            if (root.left == null && root.right == null) return null;

            // Case 2: One child
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;

            // Case 3: Two children
            Node successor = minNode(root.right);
            root.data = successor.data;
            root.right = delete(root.right, successor.data);
        }
        return root;
    }

    public static void main(String[] args) {
        Node root = null;
        int[] values = {10, 6, 15, 3, 8, 12, 18};
        for (int v : values) root = insert(root, v);

        System.out.print("Inorder before: ");
        inorder(root);
        System.out.println();

        int[] keysToDelete = {3, 12, 6};
        for (int key : keysToDelete) {
            root = delete(root, key);
            System.out.print("Inorder after deleting " + key + ": ");
            inorder(root);
            System.out.println();
        }
    }
}
