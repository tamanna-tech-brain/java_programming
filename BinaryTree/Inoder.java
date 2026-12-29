
package BinaryTree;

import java.util.ArrayList;
import java.util.Stack;

public class Inoder {

    public ArrayList<Integer> inOrder(Node root) {

        ArrayList<Integer> ans = new ArrayList<>();

        Stack<Node> st = new Stack<>();

        Node curr = root;

        while (st.size() > 0 || curr != null) {

            if (curr != null) {

                st.push(curr);
                curr = curr.left;

            } else {

                Node top = st.pop();

                ans.add(top.val);

                curr = top.right;
            }
        }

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

        Inoder obj = new Inoder();

        ArrayList<Integer> result = obj.inOrder(a);

        System.out.println(result);
    }
}
