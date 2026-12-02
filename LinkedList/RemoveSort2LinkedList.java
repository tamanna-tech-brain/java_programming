package LinkedList;

import java.util.Scanner;

public class RemoveSort2LinkedList {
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
    public static Node removeDuplicate(Node head){
        Node dummy = new Node(-1);
        Node t = dummy;
        Node i = head;
        while(i != null){
            if(i.next == null || i.val != i.next.val){
                t.next =i;
                t=i;
                i=i.next;
            }else{
                Node j = i.next;
                while(j!= null && j.val == i.val){
                    j = j.next;
                }
                i=j;
            }
        }
        t.next =null;
        return dummy.next;
    }
    public static void main(String[] args){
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
        a1 = removeDuplicate(a1);
        display(a1);
}
}
