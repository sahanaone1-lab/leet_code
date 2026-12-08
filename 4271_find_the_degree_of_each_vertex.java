class Solution {
    public int[] findDegrees(int[][] matrix) {
        int sum =0;
        int[] ans = new int[matrix.length];
        for(int i=0;i<matrix.length;i++){
            for(int j = 0;j<matrix.length;j++){
                sum += matrix[i][j];
                }
            ans[i] =sum;
            sum =0;  
            }
        
        return ans;
    }
}