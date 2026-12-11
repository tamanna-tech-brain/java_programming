package BitManipulation;

public class MatrixScore {
    public int matix(int [][] arr){
        int m = arr.length; int n = arr[0].length;
        for(int i =0; i<m; i++){
            if(arr[i][0] ==0){
                for(int j =0; j<n; j++){
                    arr[i][j] ^= 1;
                }
            }
        } 
        for(int j =0 ; j<n; j++){
            int zeros = 0; int ones = 0;
            for(int i=0; i<m; i++){
                if(arr[i][j]==0) zeros++;
                else ones++; 
            }
            if(zeros>ones){
                for(int i=0; i<m; i++){
                    arr[i][j] ^= 1;
                }
            }
        }
        int sum = 0;
        int pow = 1;
        for(int j =n-1 ; j>=0; j--){
            int zeros = 0; int ones = 0;
            for(int i=0; i<m; i++){
                if(arr[i][j]==0) zeros++;
                else ones++; 
            }
            sum += pow*ones;
        }
        return sum;
    }
}
