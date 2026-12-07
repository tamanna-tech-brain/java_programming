
package LinkedList.DoublyLL;

import java.util.Scanner;

public class ReverseDLL {

    static class DLLNode {
        int val;
        DLLNode next;
        DLLNode prev;

        DLLNode(int val) {
            this.val = val;
        }
    }

    public static void display(DLLNode head) {
        DLLNode temp = head;

        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static DLLNode reverseDLL(DLLNode head) {
        DLLNode pre = null;
        DLLNode curr = head;
        DLLNode fwd = null;

        while (curr != null) {
            fwd = curr.next;

            curr.next = pre;
            curr.prev = fwd;

            pre = curr;
            curr = fwd;
        }

        return pre;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();

        DLLNode head = null;
        DLLNode tail = null;

        System.out.println("Enter node values:");

        for (int i = 0; i < n; i++) {

            DLLNode newNode = new DLLNode(sc.nextInt());

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        System.out.println("Original DLL:");
        display(head);

        head = reverseDLL(head);

        System.out.println("Reversed DLL:");
        display(head);

        sc.close();
    }
}
