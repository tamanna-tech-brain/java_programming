package LinkedList;

import java.util.Scanner;

public class OddEvenLL {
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
    public static Node OddEven(Node head){
        Node t = head;
        Node d1 = new Node(-1);
        Node d2 = new Node(-1);
        Node t1 = d1;
        Node t2 = d2;
        while(t != null){
                t1.next = t;
                t = t.next;
                t1= t1.next;
                t2.next = t;
                if(t!=null) t = t.next;
                t2 = t2.next;
        }
        t1.next = d2.next;
        t2.next = null;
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
        display(a1);
        Node ans = OddEven(a1);
        display(ans);
    }
}
