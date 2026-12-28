package BinaryTree;

public class BalancedTree {
    static boolean flag;
    public boolean isBalanced(Node root){
        if(root==null) return true;
        flag = true;
        levels(root);
        return flag;
    }
    private int levels(Node root){
        if(root==null) return 0;
        int leftLevels = levels(root.left);
        int rightLevels = levels(root.right);
        if(Math.abs(leftLevels-rightLevels) > 1) flag = false;
        return 1 + Math.max(leftLevels,rightLevels);
    }
    public static void main(String[] args){
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);
        a.left = b;
        a.right = c;
        b.left = d;
        BalancedTree obj = new BalancedTree();
        System.out.println("Is tree balanced? " + obj.isBalanced(a));
    }
}
