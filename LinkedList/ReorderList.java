package LinkedList;

import java.util.Scanner;
public class ReorderList {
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
    public static void reorderList(Node head) {
        if(head == null || head.next == null) return;
        Node slow = head;
        Node fast = head;
        while(fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        Node second = slow.next;
        slow.next = null;
        Node prev = null;
        Node curr = second;
        while(curr != null) {
            Node temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }
        Node first = head;
        second = prev;
        while(second != null) {
            Node temp1 = first.next;
            Node temp2 = second.next;
            first.next = second;
            second.next = temp1;
            first = temp1;
            second = temp2;
        }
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
        reorderList(a1);
        display(a1);
    }
}
