package LinkedList;
import java.util.Scanner;
public class KthElement {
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
    public static void KElement(Node head, int k){
        Node slow = head;
        Node fast = head;
        for(int i =0; i<=k; i++){
            if(fast == null) return;
            fast = fast.next;
        }
        while(fast != null) {
            slow = slow.next;
            fast = fast.next;
        }
        System.out.println(slow.val);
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
        int k = sc.nextInt();
        KElement(a, k);
    }
}
