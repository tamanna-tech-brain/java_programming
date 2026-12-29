
package BinaryTree;

import java.util.ArrayList;

class Node {
    int val;
    Node left, right;

    Node(int val) {
        this.val = val;
    }
}

public class FlattenBT {

    public static void flatten(Node root) {

        if (root == null) return;

        ArrayList<Node> arr = new ArrayList<>();

        dfs(root, arr);

        for (int i = 0; i < arr.size() - 1; i++) {

            Node a = arr.get(i);
            Node b = arr.get(i + 1);

            a.right = b;
            a.left = null;
        }

        Node last = arr.get(arr.size() - 1);

        last.left = null;
        last.right = null;
    }

    private static void dfs(Node root, ArrayList<Node> arr) {

        if (root == null) return;

        arr.add(root);

        dfs(root.left, arr);
        dfs(root.right, arr);
    }

    public static void display(Node root) {
        while (root != null) {
            System.out.print(root.val + " ");
            root = root.right;
        }
    }
    public static void preorder(Node root) {
    if (root == null) return;

    System.out.print(root.val + " ");
    preorder(root.left);
    preorder(root.right);
}


public static void main(String[] args) {

    Node a = new Node(1);
    Node b = new Node(2);
    Node c = new Node(5);
    Node d = new Node(3);
    Node e = new Node(4);
    Node f = new Node(6);

    a.left = b;
    a.right = c;

    b.left = d;
    b.right = e;

    c.right = f;

    // Before flattening
    System.out.println("Before flattening:");
    preorder(a);

    // Flatten the tree
    flatten(a);

    // After flattening
    System.out.println("\nAfter flattening:");
    display(a);
}
}
