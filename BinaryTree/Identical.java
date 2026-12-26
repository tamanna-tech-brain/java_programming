package BinaryTree;

public class Identical {

    boolean isIdentical(Node p, Node q) {

        if (p == null && q == null) return true;

        if (p == null || q == null) return false;

        if (p.val != q.val) return false;

        return isIdentical(p.left, q.left) &&
               isIdentical(p.right, q.right);
    }

    public static void main(String[] args) {

        Node p = new Node(1);
        p.left = new Node(2);
        p.right = new Node(3);

        Node q = new Node(1);
        q.left = new Node(2);
        q.right = new Node(3);

        Identical obj = new Identical();

        System.out.println(obj.isIdentical(p, q));
    }
}