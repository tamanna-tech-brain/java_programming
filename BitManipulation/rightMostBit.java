package BitManipulation;

import java.util.Scanner;

public class rightMostBit {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(n | (n-1));
        // for(int i =0; i<31; i++){
        //     if((n>>i) %2 == 0){
        //         System.out.println(n | (1<<i));
        //     }
        // }
        // System.out.println(4);
    }
}
