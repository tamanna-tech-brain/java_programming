
package Queueee;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Operation {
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
        // INSERTION
        System.out.print("Enter insertion index: ");
        int idx = sc.nextInt();
        System.out.print("Enter value to insert: ");
        int val = sc.nextInt();
        Queue<Integer> temp = new LinkedList<>();
        if (idx < 0 || idx > q.size()) {
            System.out.println("Invalid insertion index!");
            sc.close();
            return;
        }
        for (int i = 0; i < idx; i++) {
            temp.add(q.remove());
        }
        temp.add(val);
        while (!q.isEmpty()) {
            temp.add(q.remove());
        }
        q = temp;
        System.out.println("Queue after insertion: " + q);
        // REMOVAL
        System.out.print("Enter removal index: ");
        int idx1 = sc.nextInt();
        Queue<Integer> temp1 = new LinkedList<>();
        if (idx1 < 0 || idx1 >= q.size()) {
            System.out.println("Invalid removal index!");
            sc.close();
            return;
        }
        int size = q.size();
        for (int i = 0; i < size; i++) {
            int val1 = q.remove();
            if (i != idx1) {
                temp1.add(val1);
            }
        }
        q = temp1;
        System.out.println("Queue after removal: " + q);
        // PEEK AT INDEX
        System.out.print("Enter index to peek: ");
        int idx2 = sc.nextInt();
        if (idx2 < 0 || idx2 >= q.size()) {
            System.out.println("Invalid peek index!");
        } else {
            int ans = -1;
            size = q.size();
            for (int i = 0; i < size; i++) {
                int val2 = q.remove();
                if (i == idx2) {
                    ans = val2;
                }
                q.add(val2);
            }
            System.out.println("Element at index " + idx2 + ": " + ans);
        }
        System.out.println("Final Queue: " + q);
    }
}
