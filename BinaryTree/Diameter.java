
package BinaryTree;

class Node {
    int val;
    Node left, right;

    Node(int val) {
        this.val = val;
    }
}

public class Diameter {

    int diameter = 0;

    private int levels(Node root) {
        if (root == null) return 0;

        int leftLevels = levels(root.left);
        int rightLevels = levels(root.right);

        diameter = Math.max(diameter, leftLevels + rightLevels);

        return 1 + Math.max(leftLevels, rightLevels);
    }

    public int diameterOfBinaryTree(Node root) {
        levels(root);
        return diameter;
    }

    public static void main(String[] args) {

        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);
        Node e = new Node(5);
        Node f = new Node(5);

        a.left = b;
        a.right = c;
        b.left = d;
        d.left = e;
        e.left = f;
        Diameter obj = new Diameter();

        int ans = obj.diameterOfBinaryTree(a);

        System.out.println(ans);
    }
}
