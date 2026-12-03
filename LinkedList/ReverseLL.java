package LinkedList;

import java.util.Scanner;

public class ReverseLL {
    public static class Node {
        int val;
        Node next;
        Node(int val) {
            this.val = val;
        }
    }
    public static void display(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
        System.out.println("");
    }
    public static Node reverseList(Node head){
        // Node temp = head;
        // ArrayList<Node> arr = new ArrayList<>();
        // while(temp != null){
        //     arr.add(temp);
        //     temp = temp.next;
        // }
        // int n = arr.size();
        // for(int i = n-1; i>=1; i--){
        //     arr.get(i).next = arr.get(i-1);
        // }
        // arr.get(0).next = null;
        // return arr.get(n-1);

        // Node curr = head;
        // Node prev = null;
        // Node fwd = null;
        // while(curr != null){
        //     fwd = curr.next;
        //     curr.next = prev;
        //     prev = curr;
        //     curr = fwd;
        // }
        // return prev;
        if(head.next == null) return head;
        Node a = head.next;
        head.next = null;
        Node b = reverseList(a);
        a.next = head;
        return b;
    }
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
        Node head = new Node(sc.nextInt());
        Node a = new Node(sc.nextInt());
        Node b = new Node(sc.nextInt());
        Node c = new Node(sc.nextInt());
        Node d = new Node(sc.nextInt());
        Node e = new Node(sc.nextInt());
        Node f = new Node(sc.nextInt());
        head.next = a;
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        System.out.println("Original Linked List:");
        display(head);
        head = reverseList(head);
        System.out.println("Reversed Linked List:");
        display(head);
    }
}