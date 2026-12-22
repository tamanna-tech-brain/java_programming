package Stacksss;

import java.util.Scanner;
import java.util.Stack;

public class RectangleHistogram {
    public int largestRectangleArea(int[] arr){
        int n = arr.length;
        int[] nse = new int[n];
        nse[n-1] =n;
        Stack<Integer> st = new Stack<>();
        st.push(n-1);
        for(int i=n-2; i>=0; i--){
            while(st.size()>0 && arr[st.peek()] >= arr[i]) st.pop();
            if(st.size()==0) nse[i] = n;
            else nse[i] = st.peek();
            st.push(i);
        }
        while(st.size()>0) st.pop();
        int[] pse = new int[n];
        pse[0] = -1;
        st.push(0);
        for(int i=1; i<n; i++){
            while(st.size()>0 && arr[st.peek()] >= arr[i]) st.pop();
            if(st.size()==0) pse[i] = n;
            else pse[i] = st.peek();
            st.push(i);
        }
        int maxArea = 0;
        for(int i =0; i<n; i++){
            int area = arr[i] * (nse[i]-pse[i]-1);
            maxArea = Math.max(maxArea,area);
        }
        return maxArea;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of bars:");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Number of bars must be positive.");
            return;
        }
        int[] arr = new int[n];

        System.out.println("Enter histogram heights:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        RectangleHistogram obj = new RectangleHistogram();

        int ans = obj.largestRectangleArea(arr);

        System.out.println("Largest Rectangle Area: " + ans);
    }
}
