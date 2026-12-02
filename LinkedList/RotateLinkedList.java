package LinkedList;

import java.util.Scanner;

public class RotateLinkedList {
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
    public static int length(Node head){
        int len =0;
        Node temp = head;
        while(temp != null){
            temp = temp.next;
            len++;
        }
        return len;
    }
    public static Node rotateRight(Node head, int k){
        if(head == null || head.next == null) {
        return head;
    }
        int n = length(head);
        k = k % n;
        if(k == 0) return head;
        Node slow = head;
        Node fast = head;
        for(int i =1; i<=k; i++){
            fast = fast.next;
        }
        while(fast.next != null){
            slow = slow.next;
            fast = fast.next;
        }
        Node a = slow.next;
        slow.next = null;
        fast.next = head;
        return a;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Node a1 = new Node(sc.nextInt());
        Node a2 = new Node(sc.nextInt());
        Node a3 = new Node(sc.nextInt());
        Node a4 = new Node(sc.nextInt());
        Node a5 = new Node(sc.nextInt());
        a1.next = a2;
        a2.next = a3;
        a3.next = a4;
        a4.next = a5;
        int k = sc.nextInt();
        a1 = rotateRight(a1, k);
        display(a1);
}
}
