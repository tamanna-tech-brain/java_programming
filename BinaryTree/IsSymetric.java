package BinaryTree;

public class IsSymetric {

    public static void main(String[] args) {

        Node root = new Node(1);

        root.left = new Node(2);
        root.right = new Node(2);

        root.left.left = new Node(3);
        root.left.right = new Node(4);

        root.right.left = new Node(4);
        root.right.right = new Node(3);

        IsSymetric obj = new IsSymetric();

        System.out.println(obj.isSymetric(root));
    }

    boolean isSymetric(Node root) {

        if (root == null) return true;

        mirror(root.left);

        return isIdentical(root.left, root.right);
    }

    boolean isIdentical(Node p, Node q) {

        if (p == null && q == null) return true;

        if (p == null || q == null) return false;

        if (p.val != q.val) return false;

        return isIdentical(p.left, q.left) &&
               isIdentical(p.right, q.right);
    }

    public static void mirror(Node root) {

        if (root == null) return;

        Node temp = root.left;
        root.left = root.right;
        root.right = temp;

        mirror(root.left);
        mirror(root.right);
    }
}