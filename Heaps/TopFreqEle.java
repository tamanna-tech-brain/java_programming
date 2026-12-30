
package Heaps;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.PriorityQueue;
import java.util.Scanner;

public class TopFreqEle {

    static class Pair implements Comparable<Pair> {
        int ele;
        int freq;

        Pair(int ele, int freq) {
            this.ele = ele;
            this.freq = freq;
        }

        public int compareTo(Pair p) {
            if (this.freq == p.freq) {
                return p.ele - this.ele;
            }
            return this.freq - p.freq;
        }
    }

    public ArrayList<Integer> TopKFreq(int[] arr, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Count frequency
        for (int ele : arr) {
            map.put(ele, map.getOrDefault(ele, 0) + 1);
        }

        // Min Heap
        PriorityQueue<Pair> pq = new PriorityQueue<>();

        for (int ele : map.keySet()) {

            int freq = map.get(ele);

            pq.add(new Pair(ele, freq));

            if (pq.size() > k) {
                pq.remove();
            }
        }

        ArrayList<Integer> ans = new ArrayList<>();

        while (pq.size() > 0) {
            Pair top = pq.remove();
            ans.add(top.ele);
        }

        return ans;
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

        System.out.print("Enter k: ");
        int k = sc.nextInt();

        if (k <= 0 || k > n) {
            System.out.println("Invalid k");
        } else {
            TopFreqEle obj = new TopFreqEle();

            ArrayList<Integer> ans = obj.TopKFreq(arr, k);

            System.out.println("Top K Frequent Elements: " + ans);
        }

        sc.close();
    }
}
