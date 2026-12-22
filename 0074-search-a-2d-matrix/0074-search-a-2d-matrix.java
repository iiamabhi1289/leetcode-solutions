class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
     //nummber of rows
     int m =matrix.length;
     if(m==0){
        return false;

     }   
     //number of columns
     int n = matrix[0].length;
     // binary search implementation
     int low=0, high = m*n-1;
     int mididx,midElement, rowidx,colidx;

     while (low<=high){
        mididx=low+(high-low)/2;
        rowidx=mididx/n;
        colidx=mididx%n;
        midElement=matrix[rowidx][colidx];

        if(target==midElement){
            return true;


        }
        else{
            if(target<midElement){
                // left side
                high=mididx-1;


            }
            else{
                low=mididx+1;
            }
        }

     }
     return false;
    }
}