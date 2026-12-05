package LinkedList;

import java.util.Scanner;

public class SplitLLTwoHalves {
    public static class Node {
        int val;
        Node next;
        Node(int val) {
            this.val = val;
        }
    }
    public static void display(Node head) {
    if (head == null) return;
    System.out.print(head.val + " ");
        Node temp = head.next;
        while (temp != head) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
    System.out.println();
}
    public static Node Pair(Node head){
        if (head == null || head.next == head) {
            return null;
        }
        Node fast = head;
        Node slow = head;
        while(fast.next != head && fast.next.next != head){
            fast = fast.next.next;
            slow = slow.next;
        }
        if (fast.next.next == head) {
            fast = fast.next;
        }
        Node head2 = slow.next;
        slow.next = head;
        fast.next = head2;
        return head2;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Node a = new Node(sc.nextInt());
        Node b = new Node(sc.nextInt());
        Node c = new Node(sc.nextInt());
        Node d = new Node(sc.nextInt());
        Node e = new Node(sc.nextInt());
        Node f = new Node(sc.nextInt());
        Node g = new Node(sc.nextInt());
        Node h = new Node(sc.nextInt());
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        f.next = g;
        g.next = h;
        h.next = a;
        display(a);
        Node head2 = Pair(a);
        System.out.println("First Linked List:");
        display(a);
        System.out.println("Second Linked List:");
        display(head2);
    }
}
