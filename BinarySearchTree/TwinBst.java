
package BinarySearchTree;

import java.util.Scanner;

public class TwinBst {

    public static class Twin {
        int max;
        int min;

        Twin(int max, int min) {
            this.max = max;
            this.min = min;
        }
    }

    boolean flag;

    boolean isBst(Node root) {
        flag = true;
        maxMin(root);
        return flag;
    }

    Twin maxMin(Node root) {

        if (root == null) {
            return new Twin(Integer.MIN_VALUE, Integer.MAX_VALUE);
        }

        Twin left = maxMin(root.left);
        Twin right = maxMin(root.right);

        int max = Math.max(root.val,
                Math.max(left.max, right.max));

        int min = Math.min(root.val,
                Math.min(left.min, right.min));

        if (root.val <= left.max) {
            flag = false;
        }
        if (root.val >= right.min) {
            flag = false;
        }
        return new Twin(max, min);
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
        TwinBst obj = new TwinBst();
        System.out.println("Checking whether the tree is BST...");
        boolean result = obj.isBst(a);
        if (result) {
            System.out.println("The given tree is a BST.");
        } else {
            System.out.println("The given tree is NOT a BST.");
        }
    }
}
