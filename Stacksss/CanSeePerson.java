package Stacksss;

import java.util.Scanner;
import java.util.Stack;

public class CanSeePerson {
    public int[] seePersonCount(int[] arr){
        int n = arr.length;
        int[] ans = new int[n];
        Stack<Integer> st = new Stack<>();
        st.push(Arr[n-1]);
        ans[n-1] = 0;
        for(int i=n-2; i>=0; i--){
            int count = 0; 
            while(st.size()>0 && st.peek()<=arr[i]){
                count++;
                st.pop();
            }
            if(st.size()>0) count++;
            ans[i] = count;
            st.push(arr[i]);
        }
        return ans;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of people:");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Enter a positive number.");
            sc.close();
            return;
        }
        int[] arr = new int[n];
        System.out.println("Enter heights:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        CanSeePerson obj = new CanSeePerson();
        int[] ans = obj.seePersonCount(arr);
        System.out.println("People visible to each person:");
        for (int i = 0; i < n; i++) {
            System.out.print(ans[i] + " ");
        }
    }
}
