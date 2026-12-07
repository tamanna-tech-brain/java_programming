package LinkedList.DoublyLL;
import java.util.Scanner;
public class FlattenDLL {
    static class DLLNode {
        int val;
        DLLNode next;
        DLLNode prev;
        DLLNode child;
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
    public static DLLNode FlattenDLL(DLLNode head) {
        if (head==null) return head;
        DLLNode curr = head;
        while(curr != null){
            if(curr.child == null) curr = curr.next;
            else{
                DLLNode fwd = curr.next;
                DLLNode c = FlattenDLL(curr.child);
                curr.child = null;
                curr.next = c;
                c.prev = curr;
                DLLNode temp =c;
                while(temp.next != null) temp = temp.next;
                temp.next = fwd;
                if (fwd != null) {
                    fwd.prev = temp;
                }
                curr = fwd;
            }
        }
        return head;
    }
    
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter number of main DLL nodes: ");
    int n = sc.nextInt();
    DLLNode head = null;
    DLLNode tail = null;
    System.out.println("Enter main DLL values:");
    for (int i = 0; i < n; i++) {
        DLLNode newNode = new DLLNode(sc.nextInt());
        if (head == null) {
            head = newNode;
            tail = newNode;
        } 
        else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }
    System.out.print("Enter position to attach child (1-based): ");
    int pos = sc.nextInt();
    DLLNode temp = head;
    for (int i = 1; i < pos && temp != null; i++) {
        temp = temp.next;
    }
    if (temp == null) {
        System.out.println("Invalid position!");
        sc.close();
        return;
    }
    System.out.print("Enter number of child nodes: ");
    int m = sc.nextInt();
    DLLNode childHead = null;
    DLLNode childTail = null;
    System.out.println("Enter child DLL values:");
    for (int i = 0; i < m; i++) {
        DLLNode newNode = new DLLNode(sc.nextInt());
        if (childHead == null) {
            childHead = newNode;
            childTail = newNode;
        } 
        else {
            childTail.next = newNode;
            newNode.prev = childTail;
            childTail = newNode;
        }
    }
    temp.child = childHead;
    System.out.println("Original DLL:");
    display(head);
    head = FlattenDLL(head);
    System.out.println("Flatten DLL:");
    display(head);
}
}
