package Queueee;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class reverse {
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
        reverse obj = new reverse();
        q = obj.reverseQueue(q);
        System.out.println("Reversed Queue: " + q);
    }
    public Queue<Integer> reverseQueue(Queue<Integer> q){
        Stack<Integer> st = new Stack<>();
        while(q.size()>0){
            st.push(q.remove());
        }
        while(st.size()>0){
            q.add(st.pop());
        }
        return q;
    }
}
