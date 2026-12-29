
package BinarySearchTree;

public class LCA {

    Node LCA(Node root, Node p, Node q) {

        if (root == null) return null;

        if (root.val > p.val && root.val > q.val) {
            return LCA(root.left, p, q);
        }

        else if (root.val < p.val && root.val < q.val) {
            return LCA(root.right, p, q);
        }

        else {
            return root;
        }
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

        Node p = d;
        Node q = e;

        LCA obj = new LCA();

        Node ans = obj.LCA(a, p, q);

        if (ans != null) {
            System.out.println("LCA: " + ans.val);
        } else {
            System.out.println("LCA not found");
        }
    }
}
