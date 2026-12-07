class Solution {
    public void DFS(char[][] mat,int i,int j){
        if(i<0 || j<0 || i>=mat.length || j>=mat[0].length){
            return;
        }
        if(mat[i][j] == '0'){
            return;
        }
        
            mat[i][j] = '0';
        DFS(mat,i-1,j);
        DFS(mat,i+1,j);
        DFS(mat,i,j-1);
        DFS(mat,i,j+1);

    }
    public int numIslands(char[][] mat) {
        int row = mat.length;
        int col = mat[0].length;
        int cnt =0;
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if (mat[i][j] == '1') {

                    cnt++;

                    DFS(mat, i, j);
                }
            }
        }
        return cnt;
    }
}