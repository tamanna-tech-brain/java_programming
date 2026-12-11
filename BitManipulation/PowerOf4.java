package BitManipulation;

import java.util.Scanner;

public class PowerOf4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n > 0 && (n & (n - 1)) == 0 && (n & 0x55555555) != 0) {
            System.out.println(true);
        } else {
            System.out.println(false);
        }
    }
}
