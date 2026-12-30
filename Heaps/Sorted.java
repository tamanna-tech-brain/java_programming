package Heaps;

import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Sorted {
    public void NearlySortedArray(int[] arr, int k){
        int idx = 0;
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int ele : arr){
            pq.add(ele);
            if(pq.size()>k) arr[idx++] = pq.remove();
        }
        while(pq.size()>0) arr[idx++] = pq.remove();
    }
    public static void main(String[] args){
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
        Sorted obj = new Sorted();
        obj.NearlySortedArray(arr, k);
        System.out.println("Sorted Array:");
        System.out.println(Arrays.toString(arr));
    }
}
