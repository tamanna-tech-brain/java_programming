
package Heaps;

import java.util.PriorityQueue;
import java.util.Scanner;

public class KClosetPoints {

    static class Triplet implements Comparable<Triplet> {
        int dist;
        int x;
        int y;

        Triplet(int dist, int x, int y) {
            this.dist = dist;
            this.x = x;
            this.y = y;
        }

        public int compareTo(Triplet t) {
            return t.dist - this.dist;
        }
    }

    public int[][] KClosest(int[][] points, int k) {

        PriorityQueue<Triplet> pq = new PriorityQueue<>();

        for (int[] point : points) {
            int x = point[0], y = point[1];
            int dist = x * x + y * y;

            pq.add(new Triplet(dist, x, y));

            if (pq.size() > k) {
                pq.remove();
            }
        }

        int[][] ans = new int[k][2];

        for (int i = 0; i < k; i++) {
            Triplet top = pq.remove();

            ans[i][0] = top.x;
            ans[i][1] = top.y;
        }

        return ans;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of points: ");
        int n = sc.nextInt();

        int[][] points = new int[n][2];

        System.out.println("Enter x and y coordinates:");

        for (int i = 0; i < n; i++) {
            points[i][0] = sc.nextInt();
            points[i][1] = sc.nextInt();
        }

        System.out.print("Enter k: ");
        int k = sc.nextInt();

        if (k <= 0 || k > n) {
            System.out.println("Invalid k");
        } else {
            KClosetPoints obj = new KClosetPoints();

            int[][] ans = obj.KClosest(points, k);

            System.out.println("K Closest Points:");

            for (int[] point : ans) {
                System.out.println(point[0] + " " + point[1]);
            }
        }

        sc.close();
    }
}
