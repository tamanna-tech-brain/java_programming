package BitManipulation;

import java.util.Scanner;

public class CheckBits {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int K = sc.nextInt();
        System.out.println((n>>K) %2 ==1);
    }
}
