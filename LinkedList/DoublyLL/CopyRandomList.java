
package LinkedList.DoublyLL;

import java.util.Scanner;

public class CopyRandomList {

    public static class Node {
        int val;
        Node next;
        Node random;

        Node(int val) {
            this.val = val;
        }
    }

    // Step 1: Create copy nodes and insert between original nodes
    public static Node copyRandomList(Node head) {

        if (head == null) return null;

        Node temp = head;

        while (temp != null) {

            Node newNode = new Node(temp.val);

            newNode.next = temp.next;
            temp.next = newNode;

            temp = newNode.next;
        }

        // Step 2: Assign random pointers
        temp = head;

        while (temp != null) {

            Node copy = temp.next;

            if (temp.random != null) {
                copy.random = temp.random.next;
            }

            temp = copy.next;
        }

        // Step 3: Separate original and copied lists
        Node dummy = new Node(-1);
        Node copyTail = dummy;

        temp = head;

        while (temp != null) {

            Node copy = temp.next;

            // Restore original list
            temp.next = copy.next;

            // Connect copied list
            copyTail.next = copy;
            copyTail = copy;

            temp = temp.next;
        }

        return dummy.next;
    }

    // Display list
    public static void display(Node head) {

        Node temp = head;

        while (temp != null) {

            System.out.print("Node: " + temp.val);

            if (temp.random != null) {
                System.out.print(" | Random: " + temp.random.val);
            } else {
                System.out.print(" | Random: null");
            }

            System.out.println();

            temp = temp.next;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("List is empty.");
            sc.close();
            return;
        }

        Node[] nodes = new Node[n];

        // Create linked list
        System.out.println("Enter node values:");

        for (int i = 0; i < n; i++) {

            nodes[i] = new Node(sc.nextInt());

            if (i > 0) {
                nodes[i - 1].next = nodes[i];
            }
        }

        // Assign random pointers using index
        System.out.println("Enter random pointer index (-1 for null):");

        for (int i = 0; i < n; i++) {

            int randomIndex = sc.nextInt();

            if (randomIndex == -1) {
                nodes[i].random = null;
            } else if (randomIndex >= 0 && randomIndex < n) {
                nodes[i].random = nodes[randomIndex];
            } else {
                System.out.println("Invalid random index!");
                sc.close();
                return;
            }
        }

        Node head = nodes[0];

        System.out.println("\nOriginal List:");
        display(head);

        Node copyHead = copyRandomList(head);

        System.out.println("\nCopied List:");
        display(copyHead);

        System.out.println("\nOriginal List After Copy:");
        display(head);

        sc.close();
    }
}
