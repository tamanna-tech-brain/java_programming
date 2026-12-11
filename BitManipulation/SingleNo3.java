package BitManipulation;
import java.util.*;
public class SingleNo3 {
    public int[] singleNm(int[] arr){
        int Xor = 0;
        for(int ele : arr){
            Xor ^= ele;
        }
        int mask = (Xor&(Xor-1))^Xor;
        int b1 = 0; int b2 =0; 
        for(int ele : arr){
            if((ele&mask)!=0) b1 ^= ele;
            else b2 ^= ele;
        }
        int[] ans = {b1, b2};
        Arrays.sort(ans);
        return ans;
    }
}
