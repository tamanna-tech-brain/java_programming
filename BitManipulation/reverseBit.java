package BitManipulation;

import java.util.Scanner;

public class reverseBit {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        long ans = 0;

        for (int i = 0; i < 32; i++) {
            long bit = n & 1;

            ans = (ans << 1) | bit;

            n = n >> 1;
        }

        System.out.println(ans);
    }
}
