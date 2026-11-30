package LinkedList;

import java.util.Scanner;

public class DetectLoop {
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
            System.out.print(temp.val + " -> ");
            temp = temp.next;
        }
        System.out.println("");
    }
    public static boolean DetectsLoop(Node head){
        Node slow = head;
        Node fast = head;
        // while(fast != null && fast.next !=null){
        while(fast != null && fast.next !=null && fast.next.next != null){
            slow = slow.next;
            fast = fast.next.next;
            if(fast == slow) return true;
        }
        return false;
    }
    public static void main(String[] args) {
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
        a5.next = a3;        
        System.out.println("Loop detected: " + DetectsLoop(a1));
    }
}
