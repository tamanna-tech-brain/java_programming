package Heaps;
public class isBinarTreeMaxHeap {
    class Node {
        int data;
        Node left, right;

        Node(int d) {
            data = d;
            left = right = null;
        }
    }
    int size;
    // Count total nodes
    private int size(Node root) {
        if (root == null) return 0;
        return 1 + size(root.left) + size(root.right);
    }
    boolean isHeap(Node tree) {
        size = size(tree);
        return isMaxHeap(tree) && isCBT(tree, 1);
    }
    // Check Complete Binary Tree
    private boolean isCBT(Node root, int idx) {
        if (root == null) return true;
        if (idx > size) return false;
        return isCBT(root.left, 2 * idx)
                && isCBT(root.right, 2 * idx + 1);
    }
    // Check Max Heap Property
    private boolean isMaxHeap(Node root) {
        if (root == null) return true;
        int leftVal = (root.left != null)
                ? root.left.data : Integer.MIN_VALUE;
        int rightVal = (root.right != null)
                ? root.right.data : Integer.MIN_VALUE;
        if (root.data < leftVal || root.data < rightVal) {
            return false;
        }
        return isMaxHeap(root.left) && isMaxHeap(root.right);
    }
    public static void main(String[] args) {
        isBinarTreeMaxHeap obj = new isBinarTreeMaxHeap();
        Node root = obj.new Node(10);
        root.left = obj.new Node(9);
        root.right = obj.new Node(8);
        root.left.left = obj.new Node(7);
        root.left.right = obj.new Node(6);
        root.right.left = obj.new Node(5);
        root.right.right = obj.new Node(4);
        if (obj.isHeap(root)) {
            System.out.println("Binary Tree is a Max Heap");
        } else {
            System.out.println("Binary Tree is NOT a Max Heap");
        }
    }
}
