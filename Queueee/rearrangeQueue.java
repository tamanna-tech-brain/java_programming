package Queueee;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class rearrangeQueue {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Queue<Integer> q = new LinkedList<>();
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        System.out.println("Enter queue elements:");
        for (int i = 0; i < n; i++) {
            q.add(sc.nextInt());
        }
        System.out.println("Original Queue: " + q);
        rearrange(q);
        System.out.println("Rearranged Queue: " + q);
    }

   public static Queue<Integer> rearrange(Queue<Integer> q) {
        Queue<Integer> q2 = new LinkedList<>();
        int n = q.size();
        for(int i =1; i<=n/2; i++){
            q2.add(q.remove());
        }
        while(q2.size()>0){
            q.add(q2.remove());
            q.add(q.remove());
        }
        return q;
    }
}
