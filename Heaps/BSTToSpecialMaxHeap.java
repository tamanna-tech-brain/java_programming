
package Heaps;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class BSTToSpecialMaxHeap {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static int idx;

    public static void ConvertToMaxHeapUtil(Node root) {

        idx = 0;

        ArrayList<Integer> in = new ArrayList<>();

        inorder(root, in);

        postorder(root, in);
    }

    // Fill values using postorder traversal
    private static void postorder(Node root, ArrayList<Integer> in) {

        if (root == null) return;

        postorder(root.left, in);
        postorder(root.right, in);

        root.data = in.get(idx++);
    }

    // Store BST values in sorted order
    private static void inorder(Node root, ArrayList<Integer> in) {

        if (root == null) return;

        inorder(root.left, in);

        in.add(root.data);

        inorder(root.right, in);
    }

    // Display tree level by level
    public static void display(Node root) {

        if (root == null) return;

        Queue<Node> q = new LinkedList<>();
        q.add(root);

        while (!q.isEmpty()) {

            Node temp = q.remove();

            System.out.print(temp.data + " ");

            if (temp.left != null) q.add(temp.left);
            if (temp.right != null) q.add(temp.right);
        }

        System.out.println();
    }

    public static void main(String[] args) {

        // Creating a BST
        Node root = new Node(4);

        root.left = new Node(2);
        root.right = new Node(6);

        root.left.left = new Node(1);
        root.left.right = new Node(3);

        root.right.left = new Node(5);
        root.right.right = new Node(7);

        System.out.println("Before conversion (Level Order):");
        display(root);

        ConvertToMaxHeapUtil(root);

        System.out.println("After conversion (Level Order):");
        display(root);
    }
}
