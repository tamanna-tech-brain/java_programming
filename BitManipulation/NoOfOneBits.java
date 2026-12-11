package BitManipulation;

import java.util.Scanner;

public class NoOfOneBits {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count = 0;
        for(int i =0; i<31; i++){
            if((n>>i) % 2 !=0) count++;
        }
        System.out.println(count);
    }
}
