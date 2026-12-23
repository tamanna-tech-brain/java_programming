package Queueee;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
public class Traversal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Queue<Integer> q = new LinkedList<>();
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        System.out.println("Enter queue elements:");
        for (int i = 0; i < n; i++) {
            int val = sc.nextInt();
            q.add(val);
        }
        System.out.println("Queue: " + q);
        System.out.println("Queue Traversal:");
        for (int i = 0; i < n; i++) {
            System.out.print(q.peek() + " ");
            q.add(q.remove());
        }
        System.out.println();
        System.out.println("Original Queue: " + q);
    }
}
