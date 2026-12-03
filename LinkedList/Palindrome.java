package LinkedList;
import java.util.Scanner;

public class Palindrome {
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
    public static Node reverse(Node head){
            Node curr = head;
            Node prev = null;
            Node fwd = null;
            while(curr != null){
                fwd = curr.next;
                curr.next = prev;
                prev = curr;
                curr = fwd;
            }
            return prev;
        }
    public static boolean isPalindrome(Node head){
    //     // Node temp = head;
    //     // ArrayList<Node> arr = new ArrayList<>();
    //     // while(temp != null){
    //     //     arr.add(temp);
    //     //     temp = temp.next;
    //     // }
    //     // int i = 0,j = arr.size()-1;
    //     // while(i<j){
    //     //     if(arr.get(i).val != arr.get(j).val) return false;
    //     //     i++; j--;
    //     // }
    //     // return true;

    if(head == null || head.next == null) return true;
        Node slow = head;
        Node fast = head;
        while(fast.next != null && fast.next.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        Node head2 = slow.next;
        slow.next = null;
        head2 = reverse(head2);
        Node i = head;
        Node j = head2;
        boolean ans = true;
        while(j != null) {
            if(i.val != j.val) {
                ans = false;
                break;
            }
            i = i.next;
            j = j.next;
        }
        head2 = reverse(head2);
        slow.next = head2;
        return ans;
    }
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
        Node a = new Node(sc.nextInt());
        Node b = new Node(sc.nextInt());
        Node c = new Node(sc.nextInt());
        Node d = new Node(sc.nextInt());
        Node e = new Node(sc.nextInt());
        Node f = new Node(sc.nextInt());
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        System.out.println("Original Linked List:");
        display(a);
        if(isPalindrome(a)) {
            System.out.println("Linked List is Palindrome");
        } else {
            System.out.println("Linked List is not Palindrome");
        }

        System.out.println("Linked List after palindrome checking:");
        display(a);
    }
}
