package Stacksss;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Stack;

public class NextGreater2 {
    public ArrayList<Integer> nextLargerElement(int[] arr){
        int n = arr.length;
        int[] nge = new int[n];
        nge[n-1] = -1;
        Stack<Integer> st = new Stack<>();
        st.push(arr[n-1]);
        for(int i = n-2; i>=0; i--){
            while(st.size()==0 && arr[i]>st.peek()) st.pop();
            if(st.size()==0) nge[i] = -1;
            else nge[i] = st.peek();
            st.push(arr[i]);
        }
        ArrayList<Integer> ans = new ArrayList<>(n);
        for(int i=0; i<n; i++){
            ans.add(nge[i]);
        }
        return ans;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        NextGreaterElement obj = new NextGreaterElement();
        ArrayList<Integer> result = obj.nextLargerElement(arr);
        System.out.println("Next Greater Elements:");
        System.out.println(result);
    }
}
