
package BinarySearchTree;

public class SortedArray {

    public Node sortedArray(int[] arr) {
        int n = arr.length;
        return convert(arr, 0, n - 1);
    }

    public Node convert(int[] arr, int lo, int hi) {

        if (lo > hi) return null;

        int mid = (lo + hi) / 2;

        Node root = new Node(arr[mid]);

        root.left = convert(arr, lo, mid - 1);

        root.right = convert(arr, mid + 1, hi);

        return root;
    }

    // Inorder traversal
    public void display(Node root) {
        if (root == null) return;

        display(root.left);
        System.out.print(root.val + " ");
        display(root.right);
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, 6, 7};

        SortedArray obj = new SortedArray();

        Node root = obj.sortedArray(arr);

        System.out.println("Inorder Traversal:");
        obj.display(root);
    }
}
