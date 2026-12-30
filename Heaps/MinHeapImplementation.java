
package Heaps;

import java.util.Arrays;

class Heap {

    int[] arr;
    int idx = 1;

    Heap(int capacity) {
        arr = new int[capacity + 1];
        Arrays.fill(arr, Integer.MAX_VALUE);
    }

    // Return minimum element
    int peek() {
        if (idx == 1) {
            System.out.println("Heap is empty");
            return -1;
        }
        return arr[1];
    }

    // Insert element
    void add(int ele) {

        if (idx == arr.length) {
            System.out.println("Heap is full");
            return;
        }

        arr[idx++] = ele;

        int root = idx - 1;

        // Heapify Up
        while (root != 1) {

            int parent = root / 2;

            if (arr[root] < arr[parent]) {

                int temp = arr[root];
                arr[root] = arr[parent];
                arr[parent] = temp;

                root = parent;
            } else {
                break;
            }
        }
    }

    // Remove minimum element
    int remove() {

        if (idx == 1) {
            System.out.println("Heap is empty");
            return -1;
        }

        int min = arr[1];

        arr[1] = arr[idx - 1];
        idx--;

        int root = 1;

        // Heapify Down
        while (root <= size()) {

            int left = 2 * root;
            int right = 2 * root + 1;

            int leftVal = (left <= size())
                    ? arr[left] : Integer.MAX_VALUE;

            int rightVal = (right <= size())
                    ? arr[right] : Integer.MAX_VALUE;

            // Already satisfying Min Heap property
            if (arr[root] <= leftVal && arr[root] <= rightVal) {
                break;
            }

            // Swap with smaller child
            if (leftVal < rightVal) {

                int temp = arr[root];
                arr[root] = arr[left];
                arr[left] = temp;

                root = left;
            } else {

                int temp = arr[root];
                arr[root] = arr[right];
                arr[right] = temp;

                root = right;
            }
        }

        return min;
    }

    // Display heap
    void display() {

        for (int i = 1; i < idx; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
    }

    // Return size
    int size() {
        return idx - 1;
    }
}

public class MinHeapImplementation {

    public static void main(String[] args) {

        Heap h = new Heap(10);

        h.add(10);
        h.add(15);
        h.add(8);
        h.add(9);
        h.add(4);

        System.out.println("Initial Min Heap:");
        h.display();

        System.out.println("Removed: " + h.remove());

        h.add(2);

        System.out.println("After adding 2:");
        h.display();

        System.out.println("Removed: " + h.remove());

        System.out.println("Final Min Heap:");
        h.display();
    }
}
