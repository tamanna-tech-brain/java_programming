package LinkedList;
import java.util.Scanner;
public class DeleteMiddle {
    public static class Node{
        int val;
        Node next;
        Node(int val){
            this.val = val;
        }
    }
    public static int display(Node head){
        int count = 0;
        Node temp = head;
        while(temp != null){
            System.out.print(temp.val+ " ");
            count++;
            temp = temp.next;
        }
        System.out.println();
        return count;
    }
    public static void deleteMiddle(Node head){
    //     int size = display(head);
    //     Node temp = head;
    //     Node prev = null;
    //     int mid = size/2;
    //     for (int i = 1; i <= mid; i++){
    //         prev = temp;
    //         temp = temp.next;
    // }
    // System.out.println("Middle element: " + temp.val);
    // prev.next = temp.next;
        Node prev = null;
        Node slow = head;
        Node fast = head;
        while(fast != null && fast.next != null) {
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }
        System.out.println(slow.val);
        prev.next=slow.next;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Node a = new Node(sc.nextInt());
        Node b = new Node(sc.nextInt());
        Node c = new Node(sc.nextInt());
        Node d = new Node(sc.nextInt());
        Node e = new Node(sc.nextInt());
        Node f = new Node(sc.nextInt());
        a.next =b;
        b.next =c;
        c.next =d;
        d.next =e;
        e.next =f;
        int size = display(a);
        System.out.println("Size: " + size);
        deleteMiddle(a);
        display(a);
    }
}
