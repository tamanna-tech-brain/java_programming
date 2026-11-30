
package LinkedList;

import java.util.Scanner;

public class SwapNodes {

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
        System.out.println("null");
    }

    public static Node swapNodes(Node head, int k) {
        Node slow = head;
        Node fast = head;
        for(int i =1; i<=k; i++){
            fast = fast.next;
        }
        while(fast != null){
            slow = slow.next;
            fast = fast.next;
        }
        fast = head;
        for(int i =1; i<=k; i++){
            fast = fast.next;
        }
        int temp = fast.val;
        fast.val = slow.val;
        slow.val = temp;
        return head;
    }

    public static void main(String[] args) {
        Node a = new Node(10);
        Node b = new Node(20);
        Node c = new Node(30);
        Node d = new Node(40);
        Node e = new Node(50);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        System.out.println("Before swapping:");
        display(a);
        Scanner sc = new Scanner(System.in);
        int k = sc.nextInt();
        System.out.println("After swapping:");
        swapNodes(a,k);
        display(a);
    }
}
