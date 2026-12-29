package BinaryTree;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Stack;

public class PostOrder {
    public ArrayList<Integer> preorder(Node root) {
        ArrayList<Integer> ans = new ArrayList<>();
        if (root == null) return ans;
        Stack<Node> st = new Stack<>();
        st.push(root);
        while (st.size() > 0) {
            Node top = st.pop();
            ans.add(top.val);
            if (top.left != null) {
                st.push(top.left);
            }
            if (top.right != null) {
                st.push(top.right);
            }
        }
        Collections.reverse(ans);
        return ans;
    }
    public static void main(String[] args) {
        Node a = new Node(3);
        Node b = new Node(4);
        Node c = new Node(2);
        Node d = new Node(-1);
        Node e = new Node(1);
        Node f = new Node(6);
        Node g = new Node(9);
        a.left = b;
        a.right = c;
        b.left = d;
        b.right = e;
        c.left = f;
        c.right = g;
        PreOrder obj = new PreOrder();
        ArrayList<Integer> result = obj.preorder(a);
        System.out.println(result);
    }
}
