package LinkedList;
import java.util.Scanner;
public class PartitionLL {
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
    public static Node partition(Node head, int x){
        Node d1 = new Node(-1);
        Node d2 = new Node(-1);
        Node t1 = d1;
        Node t2 = d2;
        Node t = head;
        while(t!=null){
            if(t.val<x){
                t1.next = t;
                t1 = t1.next;
            }
            else{
                t2.next = t;
                t2= t2.next;
            }
            t =t.next;
        }     
        t1.next = d2.next;
        t2.next = null;
        return d1.next;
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
        System.out.println("Value of x : ");
        int x = sc.nextInt();
        head = partition(head, x);
        System.out.println("Partitioned Linked List:");
        display(head);
    }
}
