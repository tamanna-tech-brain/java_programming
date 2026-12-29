
package BinarySearchTree;

import java.util.Scanner;

public class InsertBST {

    Node insert(Node root, int key) {

        if (root == null) return new Node(key);

        if (root.val < key) {
            root.right = insert(root.right, key);
        }

        else if (root.val > key) {
            root.left = insert(root.left, key);
        }

        return root;
    }

    void inorder(Node root) {

        if (root == null) return;

        inorder(root.left);
        System.out.print(root.val + " ");
        inorder(root.right);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        InsertBST obj = new InsertBST();

        Node root = null;

        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();

        System.out.println("Enter elements:");

        for (int i = 0; i < n; i++) {
            int key = sc.nextInt();
            root = obj.insert(root, key);
        }

        System.out.println("Inorder traversal:");
        obj.inorder(root);

        sc.close();
    }
}
