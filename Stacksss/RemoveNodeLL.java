package Stacksss;

import java.util.Scanner;
import java.util.Stack;

class ListNode{
    int val;
    ListNode next;
    ListNode(int val){
        this.val = val;
    }
}
public class RemoveNodeLL {
    public ListNode RemoveNodeFromLL(ListNode head){
        Stack<ListNode> st = new Stack<>();
        ListNode temp = head;
        while(temp != null){
            while(st.size() >0 && st.peek().val<temp.val)
                st.pop();
                st.push(temp);
                temp = temp.next;
        }
        while(st.size()>0){
            ListNode top = st.pop();
            top.next = temp;
            temp = top;
        }
        return temp;
    }
    public static void display(ListNode head) {

        ListNode temp = head;

        while (temp != null) {
            System.out.print(temp.val + " -> ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();
        ListNode head = null;
        ListNode tail = null;
        System.out.println("Enter linked list elements:");
        for (int i = 0; i < n; i++) {
            int val = sc.nextInt();
            ListNode newNode = new ListNode(val);
            if (head == null) {
                head = newNode;
                tail = newNode;
            } 
            else {
                tail.next = newNode;
                tail = newNode;
            }
        }
        System.out.println("Original Linked List:");
        display(head);
        RemoveNodeLL obj = new RemoveNodeLL();
        head = obj.RemoveNodeFromLL(head);
        System.out.println("Updated Linked List:");
        display(head);

    }
}
