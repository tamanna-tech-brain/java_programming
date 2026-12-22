
package Stacksss;

import java.util.Scanner;
import java.util.Stack;

public class MaxArea {

    public static int maxArea(int mat[][]) {

        int m = mat.length;
        int n = mat[0].length;

        // Convert each row into histogram heights
        for (int i = 1; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (mat[i][j] == 1) {
                    mat[i][j] += mat[i - 1][j];
                }
            }
        }

        int max = 0;

        // Find largest rectangle in every row
        for (int[] row : mat) {

            int area = largestRectangleArea(row);

            max = Math.max(max, area);
        }

        return max;
    }

    static int largestRectangleArea(int[] arr) {

        int n = arr.length;

        if (n == 0) return 0;

        int[] nse = new int[n];

        nse[n - 1] = n;

        Stack<Integer> st = new Stack<>();

        st.push(n - 1);

        // Next Smaller Element
        for (int i = n - 2; i >= 0; i--) {

            while (st.size() > 0 &&
                   arr[st.peek()] >= arr[i]) {

                st.pop();
            }

            if (st.size() == 0) {
                nse[i] = n;
            } else {
                nse[i] = st.peek();
            }

            st.push(i);
        }

        while (st.size() > 0) {
            st.pop();
        }

        int[] pse = new int[n];

        pse[0] = -1;

        st.push(0);

        // Previous Smaller Element
        for (int i = 1; i < n; i++) {

            while (st.size() > 0 &&
                   arr[st.peek()] >= arr[i]) {

                st.pop();
            }

            if (st.size() == 0) {
                pse[i] = -1;
            } else {
                pse[i] = st.peek();
            }

            st.push(i);
        }

        int maxArea = 0;

        for (int i = 0; i < n; i++) {

            int area = arr[i] * (nse[i] - pse[i] - 1);

            maxArea = Math.max(maxArea, area);
        }

        return maxArea;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter rows and columns:");

        int m = sc.nextInt();
        int n = sc.nextInt();

        int[][] mat = new int[m][n];

        System.out.println("Enter binary matrix:");

        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                mat[i][j] = sc.nextInt();
            }
        }

        int ans = maxArea(mat);

        System.out.println("Maximum Rectangle Area: " + ans);

        sc.close();
    }
}
