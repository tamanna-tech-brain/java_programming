package LinkedList;

import java.util.Scanner;

public class SwapLL {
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
    public static Node SwapingLL(Node head){
        if(head == null || head.next == null) {
            return head;
        }
        Node a = head;
        Node b = head.next;
        Node d1 = new Node(-1);
        Node c = d1;
        while(a != null && b != null){
        c.next = b;
        a.next = b.next;
        b.next = a;
        c = a;
        a = a.next;
        if(a != null) b = a.next;
        }
        return d1.next;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Node a1 = new Node(sc.nextInt());
        Node a2 = new Node(sc.nextInt());
        Node a3 = new Node(sc.nextInt());
        Node a4 = new Node(sc.nextInt());
        Node a5 = new Node(sc.nextInt());
        Node a6 = new Node(sc.nextInt());
        a1.next = a2;
        a2.next = a3;
        a3.next = a4;
        a4.next = a5;
        a5.next = a6;
        Node ans = SwapingLL(a1);
        display(ans);
    }
}
