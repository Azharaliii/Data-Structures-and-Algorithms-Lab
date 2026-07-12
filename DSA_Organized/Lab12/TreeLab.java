class TreeLab {
    public static void main(String args[]) {

        Node root1 = new Node(10);
        root1.left = new Node(6);
        root1.right = new Node(15);

        TreeLab t = new TreeLab();

        System.out.println("PreOrder");
        t.PreOrder(root1);

        System.out.println("InOrder");
        t.InOrder(root1);

        System.out.println("PostOrder");
        t.PostOrder(root1);

        t.searchKey(root1, 1);

        System.out.println("Height of tree: " + t.height(root1));
        System.out.println("Total nodes in tree: " + t.countNodes(root1));
		
		System.out.println("Leaf nodes in the tree:");
		t.printLeaves(root1);

    }

    // INSERTION
    public Node insertNode(Node root, int value) {
        if (root == null) {
            return new Node(value);
        }

        if (value < root.data) {
            root.left = insertNode(root.left, value);
        } else if (value > root.data) {
            root.right = insertNode(root.right, value);
        }
        return root;
    }

    // PREORDER
    public void PreOrder(Node root) {
        if (root == null) {
            return;
        }
        System.out.println("Node: " + root.data);
        PreOrder(root.left);
        PreOrder(root.right);
    }

    // INORDER
    public void InOrder(Node root) {
        if (root == null) {
            return;
        }
        InOrder(root.left);
        System.out.println("Node: " + root.data);
        InOrder(root.right);
    }

    // POSTORDER
    public void PostOrder(Node root) {
        if (root == null) {
            return;
        }
        PostOrder(root.left);
        PostOrder(root.right);
        System.out.println("Node: " + root.data);
    }

    // SEARCH KEY
    boolean searchKey(Node root, int key) {
        if (root == null) {
            System.out.println("Key not found");
            return false;
        }

        if (root.data == key) {
            System.out.println("Key found at node: " + root.data);
            return true;
        }

        if (key < root.data) {
            return searchKey(root.left, key);
        } else {
            return searchKey(root.right, key);
        }
    }

    // HEIGHT OF TREE
    public int height(Node root) {
        if (root == null) return 0; // change to -1 if counting edges
        int left = height(root.left);
        int right = height(root.right);
        return Math.max(left, right) + 1;
    }

    // COUNT NODES
    public int countNodes(Node root) {
        if (root == null) return 0;
        return 1 + countNodes(root.left) + countNodes(root.right);
    }
	
	// PRINT LEAF NODES
  public void printLeaves(Node root) {
    if(root == null) return;

    if(root.left == null && root.right == null) {
        System.out.println("Leaf Node: " + root.data);
        return;
    }

    printLeaves(root.left);
    printLeaves(root.right);
}

}

// NODE CLASS
class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}
