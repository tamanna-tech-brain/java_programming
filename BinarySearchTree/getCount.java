
package BinarySearchTree;

import java.util.Scanner;

public class getCount {

    int getCount(Node root, int l, int h) {

        if (root == null) return 0;

        if (root.val < l) {
            return getCount(root.right, l, h);
        }

        else if (root.val > h) {
            return getCount(root.left, l, h);
        }

        else {
            return 1 + getCount(root.left, l, h)
                     + getCount(root.right, l, h);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Creating BST
        Node a = new Node(15);
        Node b = new Node(10);
        Node c = new Node(20);
        Node d = new Node(8);
        Node e = new Node(12);
        Node f = new Node(17);
        Node g = new Node(25);

        a.left = b;
        a.right = c;

        b.left = d;
        b.right = e;

        c.left = f;
        c.right = g;

        System.out.print("Enter lower range: ");
        int l = sc.nextInt();

        System.out.print("Enter upper range: ");
        int h = sc.nextInt();

        if (l > h) {
            System.out.println("Invalid range!");
        } else {
            getCount obj = new getCount();

            int result = obj.getCount(a, l, h);

            System.out.println("Count of nodes in range: " + result);
        }

        sc.close();
    }
}
