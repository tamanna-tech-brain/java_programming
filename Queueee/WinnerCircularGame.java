package Queueee;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class WinnerCircularGame {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of friends (n): ");
        int n = sc.nextInt();
        System.out.print("Enter counting number (k): ");
        int k = sc.nextInt();
        WinnerCircularGame obj = new WinnerCircularGame();
        int winner = obj.findTheWinner(n, k);
        System.out.println("Winner is: " + winner);
    }
    public int findTheWinner(int n, int k){
        Queue<Integer> q = new LinkedList<>();
        for(int i =1; i<=n; i++){
            q.add(i);
        }
        while(q.size()>1){
            for(int i = 1; i<=k-1; i++){
                q.add(q.remove());
            }
            q.remove();
        }
        return q.peek();
    }
}
