
package BinarySearchTree;

public class FlattenToLL {

    public static void flatten(Node root) {

        Node curr = root;

        while (curr != null) {

            if (curr.left != null) {

                Node pred = curr.left;

                while (pred.right != null) {
                    pred = pred.right;
                }

                pred.right = curr.right;

                curr.right = curr.left;

                curr.left = null;
            }

            curr = curr.right;
        }
    }

    // Display flattened tree
    public static void display(Node root) {

        Node curr = root;

        while (curr != null) {
            System.out.print(curr.val + " -> ");
            curr = curr.right;
        }

        System.out.println("NULL");
    }

    public static void main(String[] args) {

        // Creating Binary Tree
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

        System.out.println("Before Flattening:");
        System.out.println("Tree created successfully.");

        flatten(a);

        System.out.println("After Flattening:");
        display(a);
    }
}
