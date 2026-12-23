package Queueee;

import java.util.Scanner;

class CircularQueue{
    int[] arr;
    int f;
    int r;
    int size;
    CircularQueue(int capacity){
        arr = new int[capacity];
    }
    void add(int val){
        if(size==arr.length){
            System.out.print("queue is full");
            return;
        }
        arr[r++] = val;
        if(r==arr.length) r=0;
        size++;
    }
    int remove(){
        if(size==0){
            System.out.print("queue is empty");
            return -1;
        }
        int frontVal = arr[f];
        f++;
        if(f==arr.length) f=0;
        size--;
        return frontVal;
    }
    int peek(){
        if(size==0){
            System.out.print("queue is full");
            return -1;
        }
        return arr[f];
    }
    void display(){
        if(size==0) return;
        if(f>r){
            for(int i=f; i<arr.length; i++){
            System.out.print(arr[i]+ " ");
        }
        }
        else{
        for(int i=f; i<r; i++){
            System.out.print(arr[i]+ " ");
        }
        for(int i=0; i<r; i++){
            System.out.print(arr[i]+ " ");
        }
    }
    System.out.println();
    }
}
public class CircularArray {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        CircularQueue q = new CircularQueue(5);
        System.out.println("Enter 5 elements:");
        for (int i = 0; i < 5; i++) {
            q.add(sc.nextInt());
        }
        System.out.println("Original Queue:");
        q.display();
        System.out.println("Removed: " + q.remove());
        System.out.println("Removed: " + q.remove());
        System.out.println("Queue after removal:");
        q.display();
        System.out.print("Enter new element: ");
        int val = sc.nextInt();
        q.add(val);
        System.out.println("Queue after insertion:");
        q.display();
        System.out.println("Front element: " + q.peek());
    }
}
