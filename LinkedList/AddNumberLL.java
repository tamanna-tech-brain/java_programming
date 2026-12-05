package LinkedList;

import java.util.Scanner;

public class AddNumberLL {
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
    public static Node reverse(Node head){
        Node prev = null;
        Node curr = head;
        while(curr != null){
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }
    public static Node LLAddNumber(Node head1, Node head2){
        Node dummy = new Node(0);
        Node temp = dummy;
        int carry = 0;
        while(head1 != null || head2 != null || carry!=0){
            int sum = carry;
            if(head1 != null){
                sum += head1.val;
                head1 = head1.next;
            }
            if(head2 != null){
                sum += head2.val;
                head2 = head2.next;
            }
            carry = sum / 10;
            Node newNode = new Node(sum % 10);
            temp.next = newNode;
            temp = temp.next;
        }
        return reverse(dummy.next);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Node head1 = new Node(sc.nextInt());
        Node a = new Node(sc.nextInt());
        Node b = new Node(sc.nextInt());
        Node c = new Node(sc.nextInt());
        Node d = new Node(sc.nextInt());

        Node head2 = new Node(sc.nextInt());
        Node e = new Node(sc.nextInt());
        Node f = new Node(sc.nextInt());
        Node g = new Node(sc.nextInt());
        Node h = new Node(sc.nextInt());
        head1.next = a;
        a.next = b;
        b.next = c;
        c.next = d;

        head2.next = e;
        e.next = f;
        f.next = g;
        g.next = h;
        Node ans = LLAddNumber(head1, head2);

        System.out.println("First Linked List:");
        display(head1);
        System.out.println("Second Linked List:");
        display(head2);
        head1 = reverse(head1);
        head2 = reverse(head2);
        System.out.println("First Linked List:");
        display(head1);
        System.out.println("Second Linked List:");
        display(head2);
        System.out.println("First Addition:");
        display(ans);
    }
}
