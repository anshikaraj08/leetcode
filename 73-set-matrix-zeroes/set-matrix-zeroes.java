class Solution {
    public void setZeroes(int[][] matrix) {
        int m=matrix.length;
         if(m==0) return ;
        int n=matrix[0].length;
        boolean firstrowzero=false;
        boolean firstcolzero=false;

       
        //first col 
        for(int i=0;i<m;++i){
            if(matrix[i][0]==0){
                firstcolzero=true;
            }
        }
        //row
        for(int i=0;i<n;++i){
            if(matrix[0][i]==0){
                firstrowzero=true;
            }
        }
        //set martkers
        for(int i=1;i<m;++i){
            for(int j=1;j<n;++j){
               if(matrix[i][j]==0){
                matrix[0][j]=0;
                matrix[i][0]=0;
               }
            }
        }
        // inner element mutation
        for(int i=1;i<m;++i){
            for(int j=1;j<n;++j){
               if(matrix[i][0]==0 || matrix[0][j]==0){
                matrix[i][j]=0;
               }
            }
        }
        //first col check
        if(firstcolzero){
            for(int i=0;i<m;++i){
                matrix[i][0]=0;
            }
        }
         //first row check
        if(firstrowzero){
            for(int i=0;i<n;++i){
                matrix[0][i]=0;
            }
        }


    }
}