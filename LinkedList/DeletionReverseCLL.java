package LinkedList;

import java.util.Scanner;

public class DeletionReverseCLL {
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
    public static Node reverseList(Node head){
        Node curr = head;
        Node prev = null;
        Node fwd = null;
        while(curr != null){
            fwd = curr.next;
            curr.next = prev;
            prev = curr;
            curr = fwd;
        }
        return prev;
    }
    public static Node reverse(Node head){
        if (head == null || head.next == head) return head;    
        Node tail = head;
        while(tail.next != head){ 
            tail = tail.next;
        }
        tail.next = null;
        Node newHead = reverseList(head);
        head.next = newHead;
        return newHead;
    }
    public static Node deleteNode(Node head, int key){
        if (head == null) return null;
        Node curr = head;
        Node prev = null;
        Node tail = head;
        while(tail.next != head) tail = tail.next;
        tail.next = null;
        if(head.val == key){
            head = head.next;
            tail.next = head;
            return head;
        }
        Node temp = head;
        Node temp2 = head.next;
        while(temp2 != null){
            if(temp2.val == key){
                temp.next = temp2.next;
                break;
            }
            temp = temp.next;
            temp2 = temp2.next;
        }
        tail.next = head;
        return head;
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
        int key = sc.nextInt();
        Node rev = reverse(a);
        System.out.println("Reversed Circular Linked List:");
        display(rev);
        rev = deleteNode(rev, key);
        System.out.println("After Deletion:");
        display(rev);
    }
}
