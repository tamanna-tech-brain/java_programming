
package Heaps;

import java.util.Scanner;

class Triplet implements Comparable<Triplet> {

    int val;
    int row;
    int col;

    Triplet(int val, int row, int col) {
        this.val = val;
        this.row = row;
        this.col = col;
    }

    public int compareTo(Triplet t) {
        return Integer.compare(this.val, t.val);
    }
}

public class SmallestRangeKLists {

    public static int[] smallestRange(int[][] nums) {

        java.util.PriorityQueue<Triplet> pq =
                new java.util.PriorityQueue<>();

        int max = Integer.MIN_VALUE;

        // Add first element of every list
        for (int i = 0; i < nums.length; i++) {

            if (nums[i].length == 0) {
                throw new IllegalArgumentException("Lists cannot be empty");
            }

            int val = nums[i][0];

            pq.add(new Triplet(val, i, 0));

            max = Math.max(max, val);
        }

        int start = 0;
        int end = Integer.MAX_VALUE;

        // Process elements
        while (pq.size() == nums.length) {

            Triplet min = pq.remove();

            int minVal = min.val;

            // Update smallest range
            if ((long) max - minVal < (long) end - start) {
                start = minVal;
                end = max;
            }

            int row = min.row;
            int col = min.col;

            // If this list has no more elements, stop
            if (col + 1 == nums[row].length) {
                break;
            }

            // Get next element from same list
            int next = nums[row][col + 1];

            pq.add(new Triplet(next, row, col + 1));

            max = Math.max(max, next);
        }

        return new int[]{start, end};
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of lists: ");
        int k = sc.nextInt();

        int[][] nums = new int[k][];

        for (int i = 0; i < k; i++) {

            System.out.print("Enter size of list " + (i + 1) + ": ");
            int n = sc.nextInt();

            nums[i] = new int[n];

            System.out.println("Enter sorted elements:");

            for (int j = 0; j < n; j++) {
                nums[i][j] = sc.nextInt();
            }
        }

        int[] ans = smallestRange(nums);

        System.out.println(
            "Smallest Range: [" + ans[0] + ", " + ans[1] + "]"
        );

        sc.close();
    }
}
