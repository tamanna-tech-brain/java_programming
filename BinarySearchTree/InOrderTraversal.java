
package BinarySearchTree;

import java.util.ArrayList;

public class InOrderTraversal {

    ArrayList<Integer> inOrder(Node root) {

        ArrayList<Integer> ans = new ArrayList<>();

        Node curr = root;

        while (curr != null) {

            if (curr.left != null) {

                Node pred = curr.left;

                while (pred.right != null && pred.right != curr) {
                    pred = pred.right;
                }

                if (pred.right == null) {

                    pred.right = curr;
                    curr = curr.left;

                } else {

                    pred.right = null;
                    ans.add(curr.val);
                    curr = curr.right;
                }
            }

            else {

                ans.add(curr.val);
                curr = curr.right;
            }
        }

        return ans;
    }

    public static void main(String[] args) {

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

        InOrderTraversal obj = new InOrderTraversal();

        ArrayList<Integer> result = obj.inOrder(a);

        System.out.println("Inorder Traversal:");
        System.out.println(result);
    }
}
