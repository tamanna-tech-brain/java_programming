
package BinaryTree;

class Node {
    int val;
    Node left;
    Node right;

    Node(int val) {
        this.val = val;
    }
}

public class Mirror {

    public static void main(String[] args) {

        // Creating nodes
        Node a = new Node(3);
        Node b = new Node(4);
        Node c = new Node(2);
        Node d = new Node(-1);
        Node e = new Node(1);
        Node f = new Node(6);
        Node g = new Node(9);

        // Connecting nodes
        a.left = b;
        a.right = c;

        b.left = d;
        b.right = e;

        c.left = f;
        c.right = g;

        // Original tree
        System.out.println("Original Binary Tree:");
        display(a);

        // Mirror the tree
        mirror(a);

        // Mirrored tree
        System.out.println("\n\nMirror Binary Tree:");
        display(a);
    }

    // Mirror function
    public static void mirror(Node root) {
        if (root == null) return;

        Node temp = root.left;
        root.left = root.right;
        root.right = temp;

        mirror(root.left);
        mirror(root.right);
    }

    // Display tree in preorder
    public static void display(Node root) {
        if (root == null) return;

        System.out.print(root.val + " ");
        display(root.left);
        display(root.right);
    }
}
