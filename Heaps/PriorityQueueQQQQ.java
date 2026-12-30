
package Heaps;

public class PriorityQueueQQQQ {

    public static void main(String[] args) {

        java.util.PriorityQueue<Integer> pq =
                new java.util.PriorityQueue<>();

        pq.add(10);
        pq.add(20);
        pq.add(30);
        pq.add(-30);

        System.out.println("Priority Queue: " + pq);
        System.out.println("Smallest element: " + pq.peek());
        System.out.println("Priority Queue: " + pq.size());
        System.out.println("Priority Queue: " + pq.remove());
        System.out.println("Smallest element: " + pq.peek());
        System.out.println("Priority Queue: " + pq);
        for(int ele : pq){
            System.out.print(ele + " ");
        }
        pq.add(14);
        pq.add(50);
        pq.add(40);
        pq.add(89);
        pq.add(24);
        pq.add(28);
        pq.add(37);
        pq.add(56);
        pq.add(100);
        pq.add(29);
        pq.add(34);
        pq.add(50);
        for(int ele : pq){
            System.out.print(ele + " ");
        }
    }
}
