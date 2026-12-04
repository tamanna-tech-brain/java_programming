package LinkedList;

import java.util.Scanner;

public class ReverseBetweenLL {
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
    
public static Node reverse(Node head) {
    Node prev = null;
    Node curr = head;

    while(curr != null) {
        Node fwd = curr.next;
        curr.next = prev;
        prev = curr;
        curr = fwd;
    }

    return prev;
}

public static Node reverseLLBetweenNode(int M, int N, Node head) {

    if(head == null || M == N) return head;

    Node dummy = new Node(-1);
    dummy.next = head;

    Node temp = dummy;

    // Find node before reversal
    for(int i = 1; i < M; i++) {
        temp = temp.next;
    }

    Node tail1 = temp;
    Node head2 = temp.next;

    // Find node after reversal section
    Node tail2 = head2;

    for(int i = 1; i < N-M+1; i++) {
        tail2 = tail2.next;
    }

    Node head3 = tail2.next;

    // Disconnect the reversal section
    tail2.next = null;

    // Reverse only the required section
    Node newHead = reverse(head2);

    // Connect all three parts
    tail1.next = newHead;
    head2.next = head3;

    return dummy.next;

        // if(head == null || M < 1 || N < M) return head;
        //  ArrayList<Node> arr = new ArrayList<>();
        //  Node temp = head;
        //  while(temp != null){
        //     arr.add(temp);
        //     temp = temp.next;
        // }
        // if(N > arr.size()) return head;
        // int i = M-1; int j = N-1;
        // while(i<j){
        //     Node t1 = arr.get(i);
        //     Node t2 = arr.get(j);
        //     arr.set(i, t2);
        //     arr.set(j, t1);
        //     i++; j--;
        // }
        // for(i =0; i<arr.size(); i++){
        //     arr.get(i).next = (i == arr.size()-1) ? null : arr.get(i+1);
        // }
        // return arr.get(0);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Node head = new Node(sc.nextInt());
        Node a = new Node(sc.nextInt());
        Node b = new Node(sc.nextInt());
        Node c = new Node(sc.nextInt());
        Node d = new Node(sc.nextInt());
        Node e = new Node(sc.nextInt());
        Node f = new Node(sc.nextInt());
        head.next = a;
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        int M = sc.nextInt();
        int N = sc.nextInt();
        Node ans = reverseLLBetweenNode(M, N , head);
        display(ans);
    }
}
