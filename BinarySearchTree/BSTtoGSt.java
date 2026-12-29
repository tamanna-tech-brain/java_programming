
package BinarySearchTree;

import java.util.ArrayList;
import java.util.Collections;

public class BSTtoGSt {

    public static void inOrder(Node root, ArrayList<Node> arr) {
        if (root == null) return;

        inOrder(root.left, arr);
        arr.add(root);
        inOrder(root.right, arr);
    }

    public static void transform(Node root) {

        ArrayList<Node> arr = new ArrayList<>();

        inOrder(root, arr);

        Collections.reverse(arr);

        int sum = 0;

        for (int i = 0; i < arr.size(); i++) {

            int val = arr.get(i).val;

            arr.get(i).val = sum;

            sum += val;
        }
    }

    // Inorder display
    public static void display(Node root) {
        if (root == null) return;

        display(root.left);
        System.out.print(root.val + " ");
        display(root.right);
    }

    public static void main(String[] args) {

        // Creating BST
        Node a = new Node(5);
        Node b = new Node(3);
        Node c = new Node(7);
        Node d = new Node(2);
        Node e = new Node(4);
        Node f = new Node(6);
        Node g = new Node(8);

        a.left = b;
        a.right = c;

        b.left = d;
        b.right = e;

        c.left = f;
        c.right = g;

        System.out.println("Original BST:");
        display(a);

        transform(a);

        System.out.println("\nGreater Sum Tree:");
        display(a);
    }
}
