class Solution {
    public void rotate(int[][] matrix) {
        int m=matrix.length;
        int n=matrix[0].length;

        for(int i=0;i<m;++i){
            for(int j=i+1;j<n;++j){
                if(i!=j){
                    int temp=matrix[i][j];
                    matrix[i][j]=matrix[j][i];
                    matrix[j][i]=temp;


                }
            }
        }
        for(int i=0;i<m;++i){
            reverse(matrix[i]);
        }
    }
     private void reverse(int[] row) {
        int left = 0;
        int right = row.length - 1;
 
        // Move both ends inward until the full row is reversed.
        while (left < right) {
            int temp = row[left];
            row[left] = row[right];
            row[right] = temp;
            left++;
            right--;
        }
    }
}