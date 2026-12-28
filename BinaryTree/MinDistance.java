
package BinaryTree;

public class MinDistance {

    int findDistance(Node root, int a, int b) {

        Node LCA = lca(root, a, b);

        if (LCA == null) return -1;

        int[] dis = {0, 0};

        dfs(LCA, a, b, 0, dis);

        return dis[0] + dis[1];
    }

    private void dfs(Node root, int a, int b, int level, int[] dis) {

        if (root == null) return;

        if (root.val == a) dis[0] = level;
        if (root.val == b) dis[1] = level;

        dfs(root.left, a, b, level + 1, dis);
        dfs(root.right, a, b, level + 1, dis);
    }

    Node lca(Node root, int p, int q) {

        if (root == null) return null;

        if (root.val == p || root.val == q) return root;

        Node l = lca(root.left, p, q);
        Node r = lca(root.right, p, q);

        if (l != null && r != null) return root;

        return (l == null) ? r : l;
    }

    public static void main(String[] args) {

        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);
        Node e = new Node(5);
        Node f = new Node(6);
        Node g = new Node(7);

        a.left = b;
        a.right = c;

        b.left = d;
        b.right = e;

        c.left = f;
        c.right = g;

        MinDistance obj = new MinDistance();

        int ans = obj.findDistance(a, 4, 5);

        System.out.println(ans);
    }
}

class Node {
    int val;
    Node left, right;

    Node(int val) {
        this.val = val;
    }
}
