
package BinarySearchTree;

import java.util.ArrayList;
import java.util.Scanner;

public class KthElement {

    public void inOrder(Node root, ArrayList<Integer> arr) {

        if (root == null) return;

        inOrder(root.left, arr);

        arr.add(root.val);

        inOrder(root.right, arr);
    }

    public int KthSmall(Node root, int k) {

        ArrayList<Integer> arr = new ArrayList<>();

        // Store inorder traversal
        inOrder(root, arr);

        if (k <= 0 || arr.size() < k) return -1;

        return arr.get(k - 1);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Creating BST
        Node a = new Node(10);
        Node b = new Node(5);
        Node c = new Node(15);
        Node d = new Node(2);
        Node e = new Node(7);
        Node f = new Node(12);
        Node g = new Node(20);

        a.left = b;
        a.right = c;

        b.left = d;
        b.right = e;

        c.left = f;
        c.right = g;

        System.out.print("Enter K: ");
        int k = sc.nextInt();

        KthElement obj = new KthElement();

        int result = obj.KthSmall(a, k);

        if (result == -1) {
            System.out.println("Invalid K");
        } else {
            System.out.println("Kth Smallest Element: " + result);
        }

        sc.close();
    }
}
