class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        
        // int s = 0, m = matrix.length;
        // while(s<m){
        //     if(matrix[s][0] > target) break;
        //     s++;
        // }

        // s--;
        // if(s>=0 && s<m) {
        //     return bs(matrix[s], target, 0, matrix[s].length - 1);
        // }

        int s = bscol(matrix, target, 0, matrix.length -1);
        if(s != -1) {
            return bs(matrix[s], target, 0, matrix[s].length - 1);
        }

        return false;
    }

    private int bscol(int[][] matrix, int target, int t, int b) {
        if(t>b) return -1;

        int m = (t+b) / 2;
        if(matrix[m][0] == target || 
            (matrix[m][0] < target && m+1 < matrix.length && matrix[m+1][0] > target) || (matrix[m][0] < target && m == matrix.length -1)
            ) {
            return m;
        } else if(matrix[m][0] < target) {
            return bscol(matrix, target, m+1, b);
        } else {
            return bscol(matrix, target, t, m-1);
        }
    }


    private boolean bs(int[] nums, int target, int l, int r) {
        if(l>r) return false;

        int m = (l+r) / 2;
        if(nums[m] == target) {
            return true;
        } else if(nums[m] < target) {
            return bs(nums, target, m+1, r);
        } else {
            return bs(nums, target, l, m-1);
        }
    }
}
