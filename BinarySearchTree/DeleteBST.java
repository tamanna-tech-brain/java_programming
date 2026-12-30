
package BinarySearchTree;

public class DeleteBST {

    Node deleteNode(Node root, int target) {

        if (root == null) return null;

        if (root.val > target) {
            root.left = deleteNode(root.left, target);
        }

        else if (root.val < target) {
            root.right = deleteNode(root.right, target);
        }

        else {
            // Delete only if it is a leaf node
            if (root.left == null && root.right == null) {
                return null;
            }
            if(root.left ==null) return root.right;
            if(root.right ==null) return root.left;
            Node pred = root.left;
            while(pred.right != null) pred = pred.right;
            root.left = deleteNode(root.left, pred.val);
            pred.left = root.left;
            pred.right = root.right;
            return pred;
        }

        return root;
    }

    void display(Node root) {
        if (root == null) return;

        display(root.left);
        System.out.print(root.val + " ");
        display(root.right);
    }

    public static void main(String[] args) {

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

        DeleteBST obj = new DeleteBST();

        System.out.println("Before deletion:");
        obj.display(a);

        int target = 15;

        a = obj.deleteNode(a, target);

        System.out.println("\nAfter deletion:");
        obj.display(a);
    }
}

