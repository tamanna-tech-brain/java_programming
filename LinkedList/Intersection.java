
package LinkedList;

import java.util.Scanner;

public class Intersection {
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
            System.out.print(temp.val + " -> ");
            temp = temp.next;
        }
        System.out.println("");
    }
    public static Node getIntersectionNode(Node head1, Node head2){
        int len1 = 0;
        Node temp1 = head1;
        while(temp1 != null){
            temp1 = temp1.next;
            len1++;
        }
        int len2 = 0;
        Node temp2 = head2;
        while(temp2 != null){
            temp2 = temp2.next;
            len2++;
        }
        temp1 = head1;
        temp2 = head2;
        if(len1>len2){
            for(int i =1; i<=len1-len2; i++){
                temp1 = temp1.next;
            }
        }
        else{
            for(int i =1; i<=len2-len1; i++){
                temp2 = temp2.next;
            }
        }
        while(temp1 != temp2){
            temp1 = temp1.next;
            temp2 = temp2.next;
        }
        return temp1;

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Node a1 = new Node(sc.nextInt());
        Node a2 = new Node(sc.nextInt());
        Node a3 = new Node(sc.nextInt());
        Node c1 = new Node(sc.nextInt());
        Node c2 = new Node(sc.nextInt());
        Node c3 = new Node(sc.nextInt());
        a1.next = a2;
        a2.next = a3;
        a3.next = c1;
        c1.next = c2;
        c2.next = c3;

        Node b1 = new Node(sc.nextInt());
        Node b2 = new Node(sc.nextInt());
        Node b3 = new Node(sc.nextInt());
        Node b4 = new Node(sc.nextInt());
        Node b5 = new Node(sc.nextInt());
        b1.next = b2;
        b1.next = b2;
        b2.next = b3;
        b3.next = b4;
        b4.next = b5;
        b5.next = c1;

        System.out.println("FIRST : " );
        display(a1);

        System.out.println("SECOND : " );
        display(b1);
        
        Node ans = getIntersectionNode(a1, b1);
        if(ans != null){
            System.out.println("Intersected : "+ans.val);
        }
        else{
            System.out.println("Not Intersected: ");
        }
    }
}
