class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        
        int s = 0, m = matrix.length;
        while(s<m){
            if(matrix[s][0] > target) break;
            s++;
        }

        if(s>0 && s<=m) {
            int res = bs(matrix[s-1], target, 0, matrix[s-1].length - 1);
            return res != -1; 
        }

        return false;
    }


    private int bs(int[] nums, int target, int l, int r) {
        if(l>r) return -1;

        int m = (l+r) / 2;
        if(nums[m] == target) {
            return m;
        } else if(nums[m] < target) {
            return bs(nums, target, m+1, r);
        } else {
            return bs(nums, target, l, m-1);
        }
    }
}
