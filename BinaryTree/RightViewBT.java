
package BinaryTree;

import java.util.ArrayList;

public class RightViewBT {

    ArrayList<Integer> rightview(Node root) {
        ArrayList<Integer> ans = new ArrayList<>();
        view(root, 0, ans);
        return ans;
    }

    private void view(Node root, int level, ArrayList<Integer> ans) {

        if (root == null) return;

        if (level >= ans.size()) {
            ans.add(root.val);
        }

        view(root.right, level + 1, ans);
        view(root.left, level + 1, ans);
    }

    public static void main(String[] args) {

        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);
        Node e = new Node(5);
        Node f = new Node(6);

        a.left = b;
        a.right = c;
        b.left = d;
        b.right = e;
        c.right = f;

        RightViewBT obj = new RightViewBT();

        System.out.println(obj.rightview(a));
    }
}

class Node {
    int val;
    Node left, right;

    Node(int val) {
        this.val = val;
    }
}
