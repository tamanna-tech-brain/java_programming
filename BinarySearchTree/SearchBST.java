
package BinarySearchTree;

import java.util.Scanner;

public class SearchBST {

    boolean search(Node root, int x) {

        if (root == null) return false;

        if (root.val == x) return true;

        else if (root.val > x) {
            return search(root.left, x);
        }

        else {
            return search(root.right, x);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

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

        SearchBST obj = new SearchBST();

        System.out.print("Enter element to search: ");
        int x = sc.nextInt();

        boolean result = obj.search(a, x);

        if (result) {
            System.out.println("Element found in BST");
        } else {
            System.out.println("Element not found in BST");
        }

        sc.close();
    }
}
