// Beginner-friendly AVL Tree (Insertion + Inorder Traversal)
public class AVLTree {

    // ---------- Node class ----------
    static class Node {
        int key;
        int height;
        Node left, right;

        Node(int key) {
            this.key = key;
            this.height = 1; // new node starts as height 1
        }
    }

    private Node root;

    // ---------- Utility methods ----------
    private int height(Node n) {
        return (n == null) ? 0 : n.height;
    }
    
    private int getBalance(Node n) {
        return (n == null) ? 0 : height(n.left) - height(n.right);
    }

    private int max(int a, int b) {
        return (a > b) ? a : b;
    }

    // ---------- Rotations ----------
    // Right Rotation (used when left-heavy)
    private Node rightRotate(Node y) {
        Node x = y.left;
        Node T2 = x.right;

        // rotate
        x.right = y;
        y.left = T2;

        // update heights
        y.height = 1 + max(height(y.left), height(y.right));
        x.height = 1 + max(height(x.left), height(x.right));

        return x; // new root
    }

    // Left Rotation (used when right-heavy)
    private Node leftRotate(Node x) {
        Node y = x.right;
        Node T2 = y.left;

        // rotate
        y.left = x;
        x.right = T2;

        // update heights
        x.height = 1 + max(height(x.left), height(x.right));
        y.height = 1 + max(height(y.left), height(y.right));

        return y; // new root
    }

    // ---------- Insert ----------
    public void insert(int key) {
        root = insert(root, key);
    }

    private Node insert(Node node, int key) {
        // 1) Normal BST insert
        if (node == null) return new Node(key);

        if (key < node.key)
            node.left = insert(node.left, key);
        else if (key > node.key)
            node.right = insert(node.right, key);
        else
            return node; // no duplicates allowed

        // 2) Update height
        node.height = 1 + max(height(node.left), height(node.right));

        // 3) Check balance
        int balance = getBalance(node);

        // 4) Fix 4 AVL cases

        // Case A: Left Left (LL)
        if (balance > 1 && key < node.left.key)
            return rightRotate(node);

        // Case B: Right Right (RR)
        if (balance < -1 && key > node.right.key)
            return leftRotate(node);

        // Case C: Left Right (LR)
        if (balance > 1 && key > node.left.key) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // Case D: Right Left (RL)
        if (balance < -1 && key < node.right.key) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node; // unchanged
    }

    // ---------- Traversals ----------
    public void inorder() {
        inorder(root);
        System.out.println();
    }

    private void inorder(Node node) {
        if (node == null) return;
        inorder(node.left);
        System.out.print(node.key + " ");
        inorder(node.right);
    }

    // ---------- Demo main ----------
    public static void main(String[] args) {
        AVLTree tree = new AVLTree();

        int[] values = {10, 20, 30, 40, 50, 25};
        for (int v : values) tree.insert(v);

        System.out.println("Inorder traversal (sorted):");
        tree.inorder();  // Expected: 10 20 25 30 40 50
    }
}
