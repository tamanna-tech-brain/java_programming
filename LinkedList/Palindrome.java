package LinkedList;
import java.util.ArrayList;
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
    public static boolean isPalindrome(Node head){
        Node temp = head;
        ArrayList<Node> arr = new ArrayList<>();
        while(temp != null){
            arr.add(temp);
            temp = temp.next;
        }
        int i = 0,j = arr.size()-1;
        while(i<j){
            if(arr.get(i).val != arr.get(j).val) return false;
            i++; j--;
        }
        return true;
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
    }
}
