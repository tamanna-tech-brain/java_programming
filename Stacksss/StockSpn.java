package Stacksss;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Stack;

public class StockSpn {
    public class Pair{
        int val;
        int idx;
        Pair(int val, int idx){
            this.val = val;
            this.idx = idx;
        }
    }
    public ArrayList<Integer> calculateSpan(int[] arr){
        int n = arr.length;
        int[] span = new int[n];
        span[0] =1;
        Stack<Pair> st = new Stack<>();
        st.push(new Pair(arr[0], 0));
        for(int i =1; i<n; i++){
            while(st.size()>0 && st.peek().val<=arr[i]){
                st.pop();
            }
            if(st.size()==0 ){
                span[i] = i-(-1);
            }
            else{
                span[i] = i-st.peek().idx;
            }
            st.push(new Pair(arr[i], i));
            }
            ArrayList<Integer> ans = new ArrayList<>();
            for(int i =0; i<n; i++){
                ans.add(span[i]);
            }
        return ans;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of days:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter stock prices:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        StockSpn obj = new StockSpn();
        ArrayList<Integer> ans = obj.calculateSpan(arr);
        System.out.println("Stock Span:");
        for (int x : ans) {
            System.out.print(x + " ");
        }
    }
}
