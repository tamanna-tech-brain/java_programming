package Heaps;
import java.util.Collections;
import java.util.PriorityQueue;
import java.util.Scanner;
public class KthSmallestEle {
    public static int KthSmallest(int[] arr, int k) {
        PriorityQueue<Integer> pq =
                new PriorityQueue<>(Collections.reverseOrder());
        for (int ele : arr) {
            pq.add(ele);
            if (pq.size() > k) {
                pq.remove();
            }
        }
        return pq.peek();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter K: ");
        int k = sc.nextInt();
        if (k <= 0 || k > n) {
            System.out.println("Invalid K");
        } else {
            int ans = KthSmallest(arr, k);
            System.out.println("Kth Smallest Element: " + ans);
        }
    }
}
