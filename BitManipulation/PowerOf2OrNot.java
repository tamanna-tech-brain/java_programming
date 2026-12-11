package BitManipulation;
import java.util.Scanner;
public class PowerOf2OrNot {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println((n & (n-1)) == 0);
        // if(n==0) System.out.println("false");
        // while(n>1){
        //     if(n%2==0) System.out.println("false");
        //     n /= 2;
        // }
        // System.out.println("true");
       
       
        // if(n==0) System.out.println("false");
        // if(n==1) System.out.println("true");
        // if(n%2==0) System.out.println("true");
        // System.out.println(PowerOf2Not(n/2));
    }
}
