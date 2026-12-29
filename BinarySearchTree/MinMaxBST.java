package BinarySearchTree;
class Node {
    int val;
    Node left;
    Node right;
    Node(int val) {
        this.val = val;
    }
}
public class MinMaxBST {
    int minValue(Node root) {
        if (root == null) return -1;
        Node temp = root;
        while (temp.left != null) {
            temp = temp.left;
        }
        return temp.val;
    }
    int maxValue(Node root) {
        if (root == null) return -1;
        Node temp = root;
        while (temp.right != null) {
            temp = temp.right;
        }
        return temp.val;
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
        MinMaxBST obj = new MinMaxBST();
        System.out.println("Minimum: " + obj.minValue(a));
        System.out.println("Maximum: " + obj.maxValue(a));
    }
}
