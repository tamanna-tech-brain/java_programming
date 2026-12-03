package LinkedList;

import java.util.Scanner;

public class Merge2SortedLL {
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
    public static Node SortMerge2LL(Node head1, Node head2){
        Node i = head1;
        Node j = head2;
        Node dummy = new Node(-1);
        Node k = dummy;
        while(i != null && j != null){
            if(i.val <= j.val){
                k.next = i;
                i = i.next;
            }
            else{
                k.next = j;
                j = j.next;
            }
            k = k.next;
        }
        if(i == null) k.next = j;
        else k.next = i;
        return dummy.next;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Node head1 = new Node(sc.nextInt());
        Node a = new Node(sc.nextInt());
        Node b = new Node(sc.nextInt());
        Node c = new Node(sc.nextInt());
        head1.next = a;
        a.next = b;
        b.next = c;
    
        Node head2 = new Node(sc.nextInt());
        Node d = new Node(sc.nextInt());
        Node e = new Node(sc.nextInt());
        Node f = new Node(sc.nextInt());
        head2.next = d;
        d.next = e;
        e.next = f;

        System.out.println("First Linked List:");
        display(head1);

        System.out.println("Second Linked List:");
        display(head2);

        Node mergedHead = SortMerge2LL(head1, head2);

        System.out.println("Merged Linked List:");
        display(mergedHead);
    }
}
