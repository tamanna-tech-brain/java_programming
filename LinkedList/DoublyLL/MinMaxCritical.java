package LinkedList.DoublyLL;

import java.util.Scanner;

public class MinMaxCritical {
    public static class Node{
        int val;
        Node next;
        Node prev;
        Node(int val){
            this.val = val;
        }
    }
    public static void display(Node head){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.val+ " ");
            temp = temp.next;
        }
        System.out.println();
    }
    public static int[] NodeCriticalPoints(Node head){
        int[] ans = {-1,-1};
        if (head == null || head.next == null ||
            head.next.next == null) {
            return ans;
        }
        int idx = 1, firstIdx = -1, lastIdx = -1, minDist = Integer.MAX_VALUE;
        Node a = head;
        Node b = a.next;
        Node c = b.next;
        while(c != null){
            if((b.val > a.val && b.val > c.val) ||(b.val < a.val && b.val < c.val)){
                System.out.println("Critical point: " + b.val + " Index: " + idx);
                if(firstIdx == -1) firstIdx = idx;
                if(lastIdx != -1) {
                    int dist = idx - lastIdx;
                    minDist = Math.min(dist, minDist);
                }
                lastIdx = idx;
            }
            idx++;
            a = a.next;
            b = b.next;
            c = c.next;
        } 
        int maxDist = lastIdx - firstIdx;
        if(maxDist == 0) maxDist = -1;
        if(minDist == Integer.MAX_VALUE) minDist = -1;
        ans[0] = minDist;
        ans[1] = maxDist;
        return ans;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of Node : ");
        int n = sc.nextInt();
        Node head =null;
        Node tail = null;
        System.out.println("Enter values of DLL : ");
        for(int i =0; i<n; i++){
            Node newNode = new Node(sc.nextInt());
            if(head == null){
                head = newNode;
                tail = newNode;
            }
            else{
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }
        display(head);
        int[] ans = NodeCriticalPoints(head);

        System.out.println("Minimum Distance: " + ans[0]);
        System.out.println("Maximum Distance: " + ans[1]);

        sc.close();
    }
}
