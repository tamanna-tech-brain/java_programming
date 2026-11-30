package LinkedList;
import java.util.ArrayList;
import java.util.List;

public class TraverseList{
    public static class Node{
        int val;
        Node next;
        Node(int val){
            this.val = val;
        }
    }
    public static List<Integer> LLTraversal(Node head){
        List<Integer> ans = new ArrayList<>();
        Node temp = head;
        while(temp != null){
            ans.add(temp.val);
            temp = temp.next;
        }
        return ans;
    }
    public static void main(String[] args){
        Node a = new Node(10);
        Node b = new Node(20);
        Node c = new Node(30);
        Node d = new Node(40);
        Node e = new Node(50);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        System.out.println(LLTraversal(a));
    }
}