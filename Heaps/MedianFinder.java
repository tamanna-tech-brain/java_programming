
package Heaps;

import java.util.PriorityQueue;
import java.util.Collections;
import java.util.Scanner;

public class MedianFinder {

    // Max Heap: Stores smaller half
    PriorityQueue<Integer> left;

    // Min Heap: Stores larger half
    PriorityQueue<Integer> right;

    public MedianFinder() {
        left = new PriorityQueue<>(Collections.reverseOrder());
        right = new PriorityQueue<>();
    }

    // Add number to data stream
    public void addNum(int num) {

        // First add to Max Heap
        left.add(num);

        // Move largest element of left to right
        right.add(left.remove());

        // Balance both heaps
        if (right.size() > left.size()) {
            left.add(right.remove());
        }
    }

    // Find median
    public double findMedian() {

        if (left.size() > right.size()) {
            return left.peek();
        }

        return (left.peek() + right.peek()) / 2.0;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        MedianFinder mf = new MedianFinder();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter elements:");

        for (int i = 0; i < n; i++) {

            int num = sc.nextInt();

            mf.addNum(num);

            System.out.println(
                "Median after adding " + num + " = " + mf.findMedian()
            );
        }

        sc.close();
    }
}
